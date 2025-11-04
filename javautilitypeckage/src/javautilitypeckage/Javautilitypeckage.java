/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javautilitypeckage;

/**
 *
 * @author Bismark Enoch
 */
import java.util.ArrayList;
import java.util.Scanner;


public class Javautilitypeckage {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         ArrayList<String> prods = new ArrayList<>();
         Scanner Scan = new Scanner ( System.in);
         
         while (prods.size() < 10){
             System.out.println("Enter a gadet:");
             String i = Scan.nextLine();
             prods.add(i);
             System.out.println(prods);         
         }
         System.out.println("Enter the index of ");
         index = Scan.nextInt();
                            
    }
    
}
