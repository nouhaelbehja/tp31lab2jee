import json
from pathlib import Path
from playwright.sync_api import sync_playwright

out = Path('docs/screenshots')
out.mkdir(parents=True, exist_ok=True)
with sync_playwright() as p:
    browser = p.chromium.launch(channel='msedge', headless=True)
    context = browser.new_context(viewport={'width': 1440, 'height': 1000}, http_credentials={'username': 'guest', 'password': 'guest'})
    page = context.new_page()
    payload = {'message': 'Je suis Nouha de 2ITE', 'sender': 'Nouha', 'subject': 'Verification capture', 'priority': 'HAUTE'}
    response = context.request.post('http://localhost:8123/publish', data=payload)
    evidence = {'method': 'POST', 'url': response.url, 'request': payload, 'status': response.status, 'response': response.text()}
    (out / 'publication.json').write_text(json.dumps(evidence, ensure_ascii=False, indent=2), encoding='utf-8')
    assert response.status == 200 and response.text() == 'Message Published'
    import html
    page.set_content('<html><meta charset="utf-8"><body style="background:#111827;color:#e5e7eb;font:22px monospace;padding:45px"><h1>Test HTTP — Nouha</h1><pre style="white-space:pre-wrap">' + html.escape(json.dumps(evidence, ensure_ascii=False, indent=2)) + '</pre></body></html>')
    page.screenshot(path=str(out / '1.png'), full_page=True)
    page.goto('http://localhost:15672/')
    page.wait_for_timeout(1500)
    if page.locator('input[name="username"]').count():
        page.locator('input[name="username"]').fill('guest')
        page.locator('input[name="password"]').fill('guest')
        page.locator('input[type="submit"]').click()
    page.wait_for_timeout(2000)
    page.goto('http://localhost:15672/#/exchanges/%2F/2ite_micro_message_exchange')
    page.wait_for_timeout(2500)
    page.screenshot(path=str(out / '2.png'), full_page=True)
    page.goto('http://localhost:15672/#/queues/%2F/2ite_micro_message_queue')
    page.wait_for_timeout(2500)
    page.screenshot(path=str(out / '3.png'), full_page=True)
    print(json.dumps(evidence, ensure_ascii=False))
    browser.close()
