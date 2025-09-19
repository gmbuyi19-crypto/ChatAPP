/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ChatApp;

import java.util.Scanner;



/**
 *
 * @author Gemima
 */
public class ChatApp {

    public static void main(String[] args, String number) {
        String newUsername;
        String newPassword;
        Login chatLogin = new Login();
        Scanner chat = new Scanner(System.in);
        
        // User enters their name and surname
        System.out.println("Please enter your name");
        String name = chat.nextLine();
        System.out.println("Please enter your surname");
        String surname = chat.nextLine();
        
        // User enters the login credentials
        System.out.println("Please enter your username");
        String username = chat.nextLine();
         System.out.println("Please enter your password");
        String password = chat.nextLine();
         System.out.println("Please enter your cellphone number");
        String cellphone = chat.nextLine();
        
        //Checking if right login credentials were used 
        if(chatLogin.checkUsername(username)&& chatLogin.checkPasswordComplexity(password)){
       System.out.println(chatLogin.registerUSER(username, password,cellphone));
       System.out.println("Enter the username you logged in with");
       newUsername = chat.nextLine();        
       System.out.println("Enter the password you logged in with");
       newPassword = chat.nextLine();
       
       System.out.println(chatLogin.returnLoginStatus(username, password, newPassword, newUsername));
       System.out.println("Welcome" + name + " " + surname + "you have been logged back in !");
           }
    }
}

