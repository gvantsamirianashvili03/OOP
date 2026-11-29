package org.example;

public class User {
   protected String username;
   protected String email;

     void displayUserInfo(String username, String email){
         this.username = username;
         this.email= email;

       System.out.println("My Usernaame: " + username);
       System.out.println("My Email: " + email);
   }

}
