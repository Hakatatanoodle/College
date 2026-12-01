/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lab_3;
//Program to check if a string is a palindrome

import java.util.Scanner;

public class Lab_3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string to check if its a palindrome:");
        String original = sc.nextLine();
        String cleanInput = original.toLowerCase();
        String reversed = new StringBuilder(cleanInput).reverse().toString();
        if(cleanInput.equals(reversed))
        {
            System.out.println("The given string :"+original+" is a palindrome");
        }
        else
        {
            System.out.println("The given string :"+original+" is not a palindrome");
        }
                
                
        
    }
}
