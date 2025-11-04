/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package token;

import java.util.StringTokenizer;


/**
 *
 * @author Bismark Enoch
 */
class StringToken{
     public void tokenizerString(String str, String delim){
      StringTokenizer st =new StringTokenizer(str, delim);
      while(st.hasMoreTokens()){
            System.out.println(st.nextToken());
      }
      
}
     
public class Token {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
 }

}