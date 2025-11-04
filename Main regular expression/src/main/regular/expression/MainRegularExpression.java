/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main.regular.expression;


import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Bismark Enoch
 */
public class MainRegularExpression {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a 10-digit number sterting with 7,8, or 9: ");
        String input = scanner.nextLine();
        
        String pattern = "^[789]\\d{9}$";
        
        Pattern regexPattern = Pattern.compile(pattern);
        
        Matcher matcher = regexPattern.matcher(input);
        
        if(matcher.matches()){
            System.out.println("Input is a valid 10-digit number starting with 7,8, or 9.");
        }else{
            System.out.println("input does not match the pattarn."); 
         }
    }
    
}
