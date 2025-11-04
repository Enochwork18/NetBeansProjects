/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classwork;

/**
 *
 * @author Bismark Enoch
 */
class Redmi extends Phone{
     int dpi;
     int refreshRate;

    public Redmi(String m, int b, int p, int y, int r, int d, int h) {
        super(m,b,p,y,r);
         dpi=d;
         refreshRate=h;
    }
     @Override
      void displayModel(){
          System.out.println("Model"+model);
      }
     void displayDpi(){
     System.out.println("dip"+dpi);
      }
      void displayRef(){
          System.out.println("Refresh rate"+refreshRate);
      }
      
           
      @Override
       void displayMem(){
           System.out.println("Mem"+intMem);
       }
       
     @Override
     void displayPrice(){
         System.out.println("Price"+ Price);
     }
}
