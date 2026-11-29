package org.example;

public class User {
    private String username;
    private String password;
    private int age;

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password1){
        password = password1;
    }

    public void setAge(int age){
        this.age = age;
    }

    //userName.length() > 0 შეგვიძლია გამოვიყენოთ.
    // !username.isBlank()- ეს სფეისებისგაანაც დაიცავს. ამის გამოყენაბაც თავისუფლას შეგვიძლია.

    public void validateUser(){
        if (username != null && !username.isEmpty() && password != null &&
                password.length() >= 8 && age >= 18) {
            System.out.println("User validation passed");
        } else {
            System.out.println("User validation failed");
        }

    }
}
