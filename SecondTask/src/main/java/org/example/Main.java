package org.example;

public class Main {
    public static void main(String[] args) {

        Admin admin = new Admin();

        admin.displayUserInfo("Gvantsa", "Gvantsa@Gmail.com");
        admin.deleteUser("Gvantsa");
        admin.deleteUser("");
        }
    }
