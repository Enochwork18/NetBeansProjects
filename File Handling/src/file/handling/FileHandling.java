/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package file.handling;

import java.util.stream.Stream;
import java.util.stream.IntStream;


/**
 *
 * @author Bismark Enoch
 */
public class FileHandling {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Stream.of("H","o","w","are","you",",friend?","end","next").
         takeWhile(s->!s.equals("end"))
                 .forEach(System.out::println);
           
        
        IntStream.iterate(4, x-> x < 11, x -> x+ 4).forEach(System.out::println);
        
        
        long count = Stream.ofNullable(100).count();
        System.out.println(count);
        count = Stream.ofNullable(null).count();
        System.out.println(count);
        
           
      
        }
    }
    

