/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testmeto;

/**
 *
 * @author Bismark Enoch
 */




public class Testmeto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        
        Book book = new Novel();
        book.print();
        Book.turnPages();
        // TODO code application logic here
    }
    
}


interface Book{
    default void print(){
        System.out.println("This is abook");
    }
   
    static void turnPages(){
        System.out.println("tttttttt");
    }
   }

interface Journal{
     default void print(){
     System.out.println("This is Journal");   
     }
}

class Novel implements Book , Journal{
       public void print(){
       Book.super.print();
       Journal.super.print();
       Book.turnPages();
        System.out.println("This is a novel");
       }
}

 
     
    
