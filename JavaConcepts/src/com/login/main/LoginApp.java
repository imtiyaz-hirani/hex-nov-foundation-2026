package com.login.main;

import com.login.service.AuthService;

import java.util.Scanner;

public class LoginApp {
    void main(){
        // To read the user input in console we can user Scanner class (java.util.*)
        Scanner sc = new Scanner(System.in);
        AuthService authService = new AuthService();
        while(true){
            IO.println("1. to Login");
            IO.println("2. to SignUp as Learner");
            IO.println("3. to Reset password");
            IO.println("0. to exit");
            int input = sc.nextInt();
            if(input == 0){  // exit scenario
                System.out.println("Exiting....");
                System.out.println("Good Bye");
                break; // this break terminate while
            }
            switch(input){
                case 1 -> {
                    IO.println("Enter username:");
                    String username = sc.next();
                    IO.println("Enter password:");
                    String password = sc.next();
                    boolean isValid = authService.processLogin(username,password);
                    if(isValid){
                        IO.println("Welcome " + username);
                        break; // comes out of switch
                    }
                    else{
                        IO.println("Invalid credentails... try again");
                        break; // comes out of switch
                    }
                }
                case 2 -> {
                    IO.println("sign up comes here ");
                    break;
                }
                case 3 -> {
                    IO.println("Password reset comes here ");
                    break;
                }
                default -> {
                    IO.println("Invalid option, try again");
                    break; // comes out of switch
                }
            }
        }

        sc.close();  // closing the input stream
    }
}
