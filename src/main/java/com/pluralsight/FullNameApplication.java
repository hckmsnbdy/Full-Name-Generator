package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
// Input for First name
        System.out.println("Please Enter your First Name:");
        String firstName = scanner.nextLine();
// Input for Middle name
        System.out.println("Please Enter your Middle Name:");
        String middleName = scanner.nextLine();
// Input for Last name
        System.out.println("Please Enter your Last Name:");
        String lastName = scanner.nextLine();
// Input for Suffix name
        System.out.println("Please Enter your Suffix:");
        String suffix = scanner.nextLine();
// Output for Full name
        System.out.println("Full Name: " + firstName.trim() + " " + middleName.trim()  + " " + lastName.trim() + "," + suffix.trim()
);



    }
}
