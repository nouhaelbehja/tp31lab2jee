package com.nouha.app;
public class CustomMessage {
public String messageId;
public String message;
public String messageDate;
public String sender;
public String subject;
public String priority;
@Override public String toString(){return "messageId="+messageId+", "+"message="+message+", "+"messageDate="+messageDate+", "+"sender="+sender+", "+"subject="+subject+", "+"priority="+priority;}
}
