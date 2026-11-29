package org.example;

public class Main {
    public static void main(String[] args) {
     User user1 = new User();
     user1.setUsername("Gvantsa");
     user1.setPassword("Gvantsa123");
     user1.setAge(25);

     user1.validateUser();

     User user2 = new User();
     user2.setUsername("");
     user2.setPassword("EvaLina123");
     user2.setAge(25);
     user2.validateUser();

    }
}