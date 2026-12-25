package com.nouha.app;
import jakarta.persistence.*;
@Entity @Table(name="user")
public class User {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String userId;
public String userName;
public String email;
public String filiere;
public String niveau;
@Override public String toString(){return "userId="+userId+", "+"userName="+userName+", "+"email="+email+", "+"filiere="+filiere+", "+"niveau="+niveau;}
}
