/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proofreviewed;

/**
 *
 * @author Bismark Enoch
 */

public class ProofReviewed {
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

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
