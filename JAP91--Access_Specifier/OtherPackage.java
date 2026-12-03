//Ye doosre package mein hai aur inheritance use nahi karta.
package app;

import college.Student;

public class OtherPackage {
    public static void main(String[] args) {
        Student s = new Student();

        // System.out.println(s.a); // Error: private
        // System.out.println(s.b); // Error: default
        // System.out.println(s.c); // Error: protected

        System.out.println("Public: " + s.d);
        s.displayPrivate();
    }
}