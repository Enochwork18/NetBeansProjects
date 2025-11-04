/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stringconverter;

/**
 *
 * @author Bismark Enoch
 */
public class StringConverter {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String inputString = " Hello, World!";
        String hexadecimalResult = stringToHexadecimal(inputString);
        System.out.println("Hexadecimal:" + hexadecimalResult );
        
        String octalResult = stringToOctal(inputString);
        System.out.println("Octal:"+ octalResult);
    }
    
    public static String  stringToHexadecimal(String input){
        StringBuilder result = new StringBuilder();
         for(char c : input.toCharArray()){
             result.append(String.format("%02x", (int) c));
         }
         return result.toString();
    }
    
    public static String stringToOctal(String input){
        StringBuilder result =new  StringBuilder();
        for(char c : input.toCharArray()) {
            result.append(String.format("%03o", (int) c));
    }
      return result.toString();
 }
}
