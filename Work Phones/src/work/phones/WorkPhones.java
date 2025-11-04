/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package work.phones;

 abstract class Phone{
       
        String name;
        String  number;
        int price;

         Phone(String n,  int p,  String nu){
           name= n;
           number= nu;
           price=p;
        }
           void displayDetails(){
           System.out.println( name +" "+ number +" "+ price);
        }
          abstract void isSamaunGalaxy();
          
    }
 
class Work extends Phone{
       String name;
       int price;
       String model; 

  public Work(String n, int p, String nu) {
        super(n, p, nu);
    }

   
    void isSamaunGalaxy() {
        System.out.println("The phone types");
    }
 }

public class WorkPhones {

    public static void main(String[] args) {
//       work  =new work("Samasug",    S10 , "Price", 5000, "");
//    }
    }
}
