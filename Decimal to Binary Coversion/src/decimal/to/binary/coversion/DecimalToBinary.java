/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package decimal.to.binary.coversion;

/**
 *
 * @author Bismark Enoch
 */
public class DecimalToBinary {
     public static String converToBinary(String decimal){
         int num= Integer.parseInt(decimal);
         return Integer.toBinaryString(num);
         
     }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String decimal = "43";
        String binary = converToBinary(decimal);
        System.out.println(binary);
        
    }
    
}
