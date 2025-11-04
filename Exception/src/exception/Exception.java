/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exception;

 class Mathematics{
     void divide(int num1, int num2)throws ArithmeticException{
         if(num2 == 0){
             throw new ArithmeticException();
         }else{
             System.out.println("num1/num2");
         }
     }
 }
/**
 *
 * @author Bismark Enoch
 */
public class Exception {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Mathematics math = new Mathematics();
          try{
              math.divide(12, 0);
          }
          catch(ArithmeticException ae){
              System.out.println("incorrect");
    }
    
}
    
}
