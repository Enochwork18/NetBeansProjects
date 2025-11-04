/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vectordemo;

import java.util.Vector;
import java.util.HashSet;

/**
 *
 * @author Bismark Enoch
 */
public class VectorDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Vector<Object> vecObj = new Vector<Object>();
            vecObj.addElement(new Integer (5));
            vecObj.addElement(new Integer(7));
            vecObj.addElement(new Integer(45));
            vecObj.addElement(new Float(9.95));
            vecObj.addElement(new Float(6.085));
            System.out.println("The fourth value is: " + (Object) vecObj);
            
             HashSet<String> balls = new HashSet<>();
                    balls.add("Fatball");
                    balls.add("Ruby");
                    balls.add("teanis");
                    balls.add("Volleyball");
                   for(String ball:balls){
                       System.out.println(ball);
                   }
                    
    }
    
}
 