package com.example;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Password: ");
        String password = sc.nextLine();
        boolean hasLength = password.length() >= 8;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        for (char ch : password.toCharArray()) {
            if (Character.isDigit(ch)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(ch)) {
                hasSpecial = true;
            }
        }
        if (hasLength && hasNumber && hasSpecial) {
            System.out.println("Password is Strong.");
        } else {
            System.out.println("Password is Weak.");
            if (!hasLength)
                System.out.println("- Password must contain at least 8 characters.");
            if (!hasNumber)
                System.out.println("- Password must contain at least one number.");
            if (!hasSpecial)
                System.out.println("- Password must contain at least one special character.");
        }
        sc.close();
    }
}
