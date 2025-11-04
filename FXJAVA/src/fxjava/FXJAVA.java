/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fxjava;

/**
 *
 * @author Bismark Enoch
 */

 class shape{
      private static shape sh = null;
      private shape(){}
   
   public static shape getInstance(){
       if (sh == null){
           sh = new shape()
          }
      return sh;
   }
 }
public class FXJAVA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         shape shobj = shape.getInstance();
        
         
         shape shobj2 = shape.getInstance();
        // TODO code application logic here
    }
    
}
