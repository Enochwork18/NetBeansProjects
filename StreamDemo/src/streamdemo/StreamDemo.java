/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package streamdemo;

import java.util.function.Function;
import java.util.stream.Stream;

/**
 *
 * @author Bismark Enoch
 */
public class StreamDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Stream<Integer> mystream = Stream.of(18,72,55,90, 100);
        mystream.takeWhile(num->num<50).forEach(num->System.out.println(num));
        // TODO code application logic here
        
        
  Function <String , Function < String , String > > 
     message = name -> msg -> ( name + msg ).toUpperCase;
        System.out.println (message.apply ("Enoch") . apply ("is good"));
    }
    
}
