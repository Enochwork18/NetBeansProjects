/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package regex.test;

import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Scanner;

/**
 *
 * @author Bismark Enoch
 */
public class RegexTest {
      

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         String flag;
         while (true){
             System.out.println("Enter expression:");
             Scanner scanner = new Scanner(System.in);
             Pattern pattern1 = Pattern.compile(scanner.next());
             scanner.nextLine();
             System.out.println("Enterstring to search:");
             Matcher matcher1 = pattern1.matcher (scanner.next());
             boolean found = false;
             while (matcher1.find()){
                 System.out.printf("Found the text" + "\" %s\" starting at" + "index %d and ending at index %d.%n", matcher1.group(), matcher1.start(), matcher1.end()); 
                 found = true;
             }
             if (! found){
                 System.out.println("No match found. \n");
             }
             System.out.println("Press x to exit or y to continue");
             System.out.println("Enter your choice:");
             flag = scanner.next();
             if(flag.equals("x"))
                 System.out.println(0);
             else
            continue;
         }
    }  
}
