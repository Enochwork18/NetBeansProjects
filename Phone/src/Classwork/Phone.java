/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Classwork;

abstract class Phone{
         String model;
         int Number;
         int Price;
         int Year;
         int intMem;
         Phone(String m, int n, int p, int y, int r){
             model = m;
             Number=n;
             Price=p;
             Year=y;
             intMem=r;
         }
         abstract void displayModel();
         abstract void displayMem();
         abstract void displayPrice();

         


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Phone SamsungS10=new Ssamsung("A",1, 176000,2005,3,3,7);
        SamsungS10.displayModel();
        SamsungS10.displayPrice();
        SamsungS10.displayMem();
   
        Phone Redmia12=new Redmi("B", 3, 5000, 2006, 2,6,9);
        Redmia12.displayModel();
        Redmia12.displayPrice();
        Redmia12.displayMem();
    }

}

