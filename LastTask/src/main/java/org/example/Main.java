package org.example;

public class Main {
    public static void main(String[] args) {

     Admin admin = new Admin();
     admin.username = "Gvantsa";
     admin.checkAccess();
     admin.displayRole();


     System.out.println("My name : " + admin.username);


    }
}