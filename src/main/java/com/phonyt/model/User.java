package com.phonyt.model;

public class User {
    private String fullname;
    private String number;
    private String email;
    private String password;

    
  public User(String fullname, String number, String email, String password) {
	  this.fullname = fullname;
	  this.number = number;
	  this.email = email;
	  this.password = password;
  }


public String getFullname() {
	return fullname;
}


public void setFullname(String fullname) {
	this.fullname = fullname;
}


public String getNumber() {
	return number;
}


public void setNumber(String number) {
	this.number = number;
}


public String getEmail() {
	return email;
}


public void setEmail(String email) {
	this.email = email;
}


public String getPassword() {
	return password;
}


public void setPassword(String password) {
	this.password = password;
}
  
}
