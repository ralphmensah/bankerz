package com.example.helloapp.repo;

public class User {
    private int id;
    private String fname,lname, email, phone,dob, password, cPassword;

    public User(){}

    public User(int id, String fname, String lname, String email, String phone,String dob,String password, String cPassword){
        this.id = id;
        this.fname = fname;
        this.lname = lname;
        this.email = email;
        this.phone = phone;
        this.dob = dob;
        this. password = password;
        this.cPassword = cPassword;
    }

    public int getId(){
        return id;
    }

    public String getEmail(){
        return email;
    }
    public String getPhone(){
        return  phone;
    }
    public String getPassword(){
        return password;
    }
    public String getCPassword(){
        return cPassword;
    }

    public String getDob() {
        return dob;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setCPassword(String cPassword) {
        this.cPassword = cPassword;
    }
    public void setDob(String dob) {
        this.dob = dob;
    }
}
