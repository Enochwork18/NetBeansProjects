/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package file.handling;
import java.util.stream.IntStream;
/**
 *
 * @author Bismark Enoch
 */
public class   Tester{
      public static void main(String[] args) {
        // TODO code application logic here
//        Stream.of("H","o","w","are","you",",friend?","end","next").
//         takeWhile(s->!s.equals("end"))
//                 .forEach(System.out::print);
        
        IntStream.iterate(4, x-> x < 11, x -> x+ 4).forEach(System.out::println);
    }
}
