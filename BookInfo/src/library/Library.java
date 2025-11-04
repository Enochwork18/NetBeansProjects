/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package library;
import bookinfo.Publisher;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 *
 * @author Bismark Enoch
 * 
 */
interface Book{
    String getAuthor();
    String getTitle();
    
    default void display(){
        System.out.println("Title " + getTitle());
    }
}
class Bookinfo implements Book, Publisher{
    private String author;
    private String title;
    private String publisherName;
    private String publisherAddress;
    
    public Bookinfo(String author,String title,
      String publisherName,String publisherAddress){
        this.author = author;
        this.title= title;
        this.publisherName = publisherName;
        this.publisherAddress = publisherAddress;
    }
    
   @Override
   public String getTitle(){
       return title;
   }
    
   @Override 
   public String getAuthor(){
       return author;
   }
   @Override 
   public String getAddress(){
       return publisherAddress;
   }
    @Override 
   public String getName(){
       return publisherName;
   }
   
    @Override 
   public void display(){
        System.out.println("Title:" + getTitle());
        System.out.println("Author:" + getAuthor());
        System.out.println("Publisher:" + getName());
        System.out.println("Address:" + getAddress());  
   } 
}

public class Library {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        List <String> BookInfo = new ArrayList<>();
        BookInfo.add("Think and Grow Rich");
        BookInfo.add("Global Economy");
        BookInfo.add("The intelligent investor");
        BookInfo.add("you can Win");
        BookInfo.add("The Art of War");
        BookInfo.add("Habit Markes Perfect");
        BookInfo.add("Gulliver's Travel");
        BookInfo.add("The Black Sheep");
        BookInfo.add("War and Peace");
        BookInfo.add("The Odyssey");
        
        Predicate <String> startWithT = title -> title.startsWith("T");
        BookInfo.stream().filter(startWithT).forEach(System.out::println);
    }
}