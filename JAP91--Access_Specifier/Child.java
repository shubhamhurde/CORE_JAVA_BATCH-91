//Ye doosre package mein hai, lekin Student ko extend karta hai.
package app;

import college.Student;

public class Child extends Student {
    public void display() {
        // System.out.println(a); // Error: private
        // System.out.println(b); // Error: default

        System.out.println("Protected: " + c);
        System.out.println("Public: " + d);
    }

    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}