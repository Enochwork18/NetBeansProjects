/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.BiFunction;
/**
 *
 * @author Bismark Enoch
 */
interface Respect{
    
  void greet();
  
}
  class Greet{
      
       public static void greeting(){
           System.out.println("GoodMorning");
           
       }
       
            public void SayHello(){
               System.out.println(" Hello");
               
           }  
            
            public static boolean CheekAge(int age){
                if (age > 18) {
                    return true;
                }else{
                  return false;
         }
       }
     }
public class Main{
          
    public static void main(String[] args) {
       Respect Robj = Greet::greeting;
       Robj.greet();
       
//       Respect Robj =(System.out.println("greet");
//       Robj.greet(); 
      
       Greet gobj = new Greet();
       Respect robj2 = gobj::SayHello;
       robj2.greet();
       
       Predicate <Integer> Pr = a -> a > 18;
       System.out.println(Pr.test(35));
        
       Predicate <Float>    Pr2 = b -> b <0.4;
       System.out.println(Pr2.test((float) 0.5));
        
       Predicate <String>Pr3 = c -> c == "Ade";
       System.out.println(Pr3.test("Enoch"));

       Predicate <Integer> Probj = Greet::CheekAge;
       System.out.println(Probj.test(20));
       
       
       String Product = "Laptop";
       
       Supplier <String>Sup = () -> Product.toUpperCase();
       System.out.println(Sup.get());
       
       Supplier <Integer> Sup2 = () -> Product.length();
       System.out.println(Sup2.get());
       
       
       Consumer <String> Consume = t -> System.out.println(t);
       Consume.accept("Enoch");
       
       Consumer <Integer> con = x -> System.out.println( x + 2 );
       con.accept(2); 
       
       BiConsumer <String,Integer> bicon = (name,age)->
       System.out.println(name + " " + age);
       bicon.accept("Enoch",19);
       
       Function <String,Integer> fun = (y)->y.length();
  
       System.out.println(fun.apply("Apple"));
       
       Function <Integer,String> func = x -> Integer.toBinaryString(x);
     
       System.out.println(func.apply(11));
       
       BiFunction <Integer,Integer,Integer> f1 =(x,y) -> x + y;
       
       System.out.println(f1.apply(12,11));
       
       Function <Integer,Integer> f2 = x -> x * x;
       
       System.out.println(f1.andThen(f2).apply(2,2));
        // TODO code appl3ication logic here
    }
    
}
