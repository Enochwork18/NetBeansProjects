/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bookmanager;
import java.util.*;
import java.util.stream.*;

/**
 *
 * @author Bismark Enoch
 */
class ProofReviewed{
     public static int countEmptyStrings(String text){
         return text.split("\\s+").length - text.replaceAll("\\s+","").length();
     }
     public static int countStringsStartingWitAlphabet(String text, char alhphabet){
           return text.split("\\s+").length - text.replaceAll("[^" + alhphabet + "\\w\\s]+", "").split("\\s+").length;
     }
       public static String convertCountryNamesToUppercase(String text, String[] countryNames){
           for (String country : countryNames){
                text = text.replaceAll("\\b" + country + "\\b", country.toUpperCase());
           }
           return text;
       }
         public static void calculateStatisticsPerPage(String text ) {
             String[] pages = text.split("\\n");
             for (int i = 0; i < pages.length; i++){
                 String[] numbers = pages[i].split("\\s");
                 int max = Integer.MIN_VALUE;
                 int min = Integer.MAX_VALUE;
                 int sum = 0;
                 double average = 0.0;
                 int count = 0;
                 
                for (String number : numbers){
                    if (number.matches("\\d+")){
                      int value = Integer.parseInt(number);
                      max = Math.max(max, value);
                      min = Math.min(min, value); 
                      sum += value;
                      count++;
                    }
                } 
                if (count > 0){
                    average = (double) sum / count;
                }
                
                System.out.println("Page"+ (i + 1) + ":");
                System.out.println("Maximum: " + max);
                System.out.println("Minimum: " + min);
                System.out.println("Summation: " + sum);
                System.out.println("Average: " + average);
                   
        }
    }
}

public class BookManager {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String[] booklist = {"Think and Grow Rich", "Global Economy", "The Intelligent Investor","You Can Win",
        "The Art of War", "Habit Makes Perfect", "Gulliver's Travel","War and Peace","The Odyssey"};
        Stream<String> bookStream = Arrays.stream(booklist);
        
        long count = bookStream.filter(title -> title.startsWith("T")).count();
        System.out.println("Count of book titles startin wit 'T': "+ count);
        
        bookStream = Arrays.stream(booklist);
        bookStream.filter(title -> title.length() > 8 && !title.isEmpty()).forEach(System.out::println);
        
        bookStream = Arrays.stream(booklist);
        List<Integer> bookCounts = bookStream.map(String::length).collect(Collectors.toList());
        int highestCount = bookCounts.stream().max(Integer::compareTo).orElse(0);
        System.out.println("Highest number of books:"+ highestCount);
        
        bookStream = Arrays.stream(booklist);
        int totalBooks = bookStream.mapToInt(String::length).reduce(0,Integer::sum);
        System.out.println("Sum of book lengths:" + totalBooks);
        
        bookStream = Arrays.stream(booklist);
        bookStream.map(title -> title.startsWith("G") ? title.toUpperCase() : title).forEach(System.out::println);
    }
    
}
