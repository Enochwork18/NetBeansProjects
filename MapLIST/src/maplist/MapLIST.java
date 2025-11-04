/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package maplist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Bismark Enoch
 */
public class MapLIST {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here        
        Map<String, Integer> map1 = new HashMap<String, Integer>();
        map1.put("A", 1);
        map1.put("B", 2);
        map1.put("C", 3);

//        Map<String, Integer> map2 = new HashMap<>();  
//        map2.put("x", 10);
//        map2.put("Y", 20);
//        map2.put("Z", 30);
        
         
        
  List<Map.Entry<String, Integer>> mapList = new ArrayList<>( map1.entrySet());
        System.out.println("map:");
    for( Map.Entry<String, Integer> entry : mapList){
        System.out.println( "Name:" + entry.getKey());
    }
  }
}

