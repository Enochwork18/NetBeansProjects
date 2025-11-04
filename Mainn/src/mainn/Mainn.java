/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainn;
//
//import java.util.logging.Logger;
//import java.util.logging.

/**
 *
 * @author Bismark Enoch
 * 
 */
class CustomArgumentException extends Exception{
         public CustomArgumentException(String message){
             super(message);
         }
}

public class Mainn {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
            try{
                if(args.length != 2){
                   throw new CustomArgumentException("Incorrect number of arguments passed");
                }
                int arg1 = Integer.parseInt(args[0]);
                int arg2 = Integer.parseInt(args[1]);
                performArithmeticOperations(arg1, arg2);
            } catch (NumberFormatException e){
                System.out.println("Incorrect data type for arguments. Only numbers are allowed.");
            } catch (CustomArgumentException e){
                System.out.println(e.getMessage());
            }
        // TODO code application logic here
    }
    
    public static void performArithmeticOperations(int arg1, int arg2){
         int addition = arg1 + arg2;
         int subtraction = arg1 - arg2;
        
//         Assertion
    assert subtraction >= 0 : "Subtraction result is less than 0";
    
        System.out.println("Addition: " + addition);
        System.out.println("Subtraction " + subtraction);
    
    }
    
}
    