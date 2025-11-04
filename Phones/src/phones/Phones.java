/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package phones;

/**
 *
 * @author Bismark Enoch
 */
public class Phones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Phone SamsungS10=new Samsung("A",1, 176000,2005,3,3,7);
        SamsungS10.displayModel();
        SamsungS10.displayPrice();
        SamsungS10.displayMem();
   
        Phone Redmia12=new Redmi("B", 3, 5000, 2006, 2,6,9);
        Redmia12.displayModel();
        Redmia12.displayPrice();
        Redmia12.displayMem();
    }
        // TODO code application logic here
    }
    
}
