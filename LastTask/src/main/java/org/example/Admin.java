package org.example;

public class Admin extends User implements Access{
// დეფოლტადაც შეგვიძლია იყოს პირდაპირ void displayRole
//  გავაფართოვე მთავარია არ შევამცირო, checkAccess ვერ იქნება public-ის გარეშე.

    @Override
    public void displayRole(){
        System.out.println("Role: Admin");
    }

    @Override
    public void checkAccess(){
        System.out.println("Access granted");
    }
}
