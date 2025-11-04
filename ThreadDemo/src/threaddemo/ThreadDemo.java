/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package threaddemo;

/**
 *
 * @author Bismark Enoch
 */
public class ThreadDemo extends Thread{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ThreadDemo objTh=new ThreadDemo() ;
        Thread t = new ThreadDemo(objTh);
        
        try{
            t.start();
            System.out.println("");
            Thread.activeCount
        }
    }
    
}
