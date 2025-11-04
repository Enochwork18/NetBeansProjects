/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package bookinfo;

/**
 *
 * @author Bismark Enoch
 */
public interface Publisher {
    String getName();
    String getAddress();
    
    default void display(){
        System.out.println("Publisher: " + getName());
    }  
}


