/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main.alphanumeric.characters;

//import java.util.regex.Pattern;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
//import java.util.regex.Matcher;

/**
 *
 * @author Bismark Enoch
 */
public class MainAlphanumericCharacters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//      String input = "Abcd12";
        
        System.out.print("Enter input: ");
        String input = scanner.nextLine();
        
//      String pattern = "^[a-ZA-Z]{2}[a-zA-Z0-9]{4}$";
        String pattern = "^[a-zA-Z0-9]+$";
        
        Pattern regexPattern = Pattern.compile(pattern);
        
        Matcher matcher = regexPattern.matcher(input);
        
        if(matcher.matches()){
            System.out.println("Input contains exactly six alphanumeric characters");
        }else{
            System.out.println("input does not match the pattarn."); 
         }
//         scanner.close();
    } 
}
