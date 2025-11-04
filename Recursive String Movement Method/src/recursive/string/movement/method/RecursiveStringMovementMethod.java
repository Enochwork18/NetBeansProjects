/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package recursive.string.movement.method;

/**
 *
 * @author Bismark Enoch
 */
public class RecursiveStringMovementMethod {
      public static String moveLeft(String str, int n){
           if (n <= 0){
               return str;
           } 
           if (str.length() <= n) {
               return str;
           }
           String leftPart = str.substring(0, n);
           String rightPart = str.substring(n);
           
           return rightPart + leftPart;
      }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String input = "CRYBABY";
        int n = 2;
        
        String result = moveLeft(input, n);
        System.out.println(result);
    }
    
}
