
package com.mycompany.lab3_qn2;

import java.util.Arrays;
import java.util.Scanner;

//Program to arrange the given string in alphabetical order

public class Lab3_qn2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string to arrange it in alphabetic order: ");
        String inString = sc.nextLine();
        char[] charArray = inString.toCharArray();
        Arrays.sort(charArray);
        String sortedString = new String(charArray);
        System.out.println("Original String: "+inString);
        System.out.println("Alphabetical order: "+sortedString);
        
    }
}
