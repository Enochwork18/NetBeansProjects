/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package textfile;
//import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 *
 * @author Bismark Enoch
 */
public class TextFile {
//
    /**
     * @param args the command line arguments
     */
    public static void main(String[]args) throws IOException{
        
//        File fileObj = new File ("c:/java/Inside.txt");
//        File file2Obj = new File ("c:/java/Outside.txt");
        
        FileInputStream inObj = null;
        
        FileOutputStream outObj = null;
        
        try{
            inObj = new FileInputStream("c:/java/hello.txt");
            outObj = new FileOutputStream("outagain.txt");
            
            int ch;
            
            while ((ch = inObj.read()) != -1){
                outObj.write(ch);
            }
        }finally{
            if(inObj !=null){
                inObj.close();
            }
            if(outObj !=null){
                outObj.close();
            }
        }
        // TODO code application logic here
    }
    
}
