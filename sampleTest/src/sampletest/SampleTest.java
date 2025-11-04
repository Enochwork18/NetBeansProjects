/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sampletest;

/**
 *
 * @author Bismark Enoch
 */
public class SampleTest {
    
    public interface OperationalInterface{
        int mathematicalOperation(int a, int b);
    }
    
    public static void ApplyOperation(int a , int b, OperationalInterface op){
        int result = op.mathematicalOperation(a, b);
        System.out.println("Result:" + result);
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        OperationalInterface addition = (int firstNumber, int secondNumber) -> firstNumber + secondNumber;
        ApplyOperation(10, 5, addition);
        
        OperationalInterface subtraction = (int firstNumber, int secondNumber) -> firstNumber - secondNumber;
        ApplyOperation(10, 5, subtraction);
        
        OperationalInterface multiplication = (int firstNumber, int secondNumber) -> firstNumber - secondNumber;
        ApplyOperation(10, 5, multiplication);
        
        OperationalInterface division = (int firstNumber, int secondNumber) -> {
               try{
                   return firstNumber / secondNumber;
               } catch (ArithmeticException e){
                   System.out.println("Error: Division by zero");
                   return 0;
               }
           };
           ApplyOperation( 10, 0, division);
           
           OperationalInterface remainder = (int firstNumber, int seconNumber) -> {
                try{
                   return firstNumber % seconNumber;
               } catch (ArithmeticException e){
                   System.out.println("Error: Division by zero");
                   return 0;
               }
           };
           ApplyOperation( 10, 0, remainder);
           
            OperationalInterface isPrime = (int firstNumber, int seconNumber) -> {
                try{
                   return firstNumber % seconNumber;
               } catch (ArithmeticException e){
                   System.out.println("Error: Division by zero");
                   return 0;
               }
           };
           ApplyOperation( 10, 0,isPrime);
         }
    }
    

