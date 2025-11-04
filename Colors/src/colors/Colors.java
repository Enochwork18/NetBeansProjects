/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colors;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Colors {
    private HashSet<String> hashSet;
    private LinkedHashSet<String> linkedHashSet;
    private TreeSet<String> treeSet;
    
    public Colors() {
        hashSet = new HashSet<>();
        linkedHashSet = new LinkedHashSet<>();
        treeSet = new TreeSet<>();
    }

    public void addElements() {
        hashSet.add("Pink");
        hashSet.add("Blue");
        hashSet.add("Black");
        hashSet.add("Red");
        hashSet.add("Green");
     
        linkedHashSet.add("Pink");
        linkedHashSet.add("Blue");
        linkedHashSet.add("Black");
        linkedHashSet.add("Red");
        linkedHashSet.add("Green"); 
     
        treeSet.add("Pink");
        treeSet.add("Blue");
        treeSet.add("Black");
        treeSet.add("Red");
        treeSet.add("Green");
    }
    
    public void printElements() {
        System.out.println("HashSet Element:");
        for (String element : hashSet) {
            System.out.println(element);
        }
        System.out.println("\nLinkedHashSet Element:");
        for (String element : linkedHashSet) {
            System.out.println(element);
        }
        System.out.println("\nTreeSet Element:");
        for (String element : treeSet) {
            System.out.println(element);
        }
    }
    
    public void compareElements() {
        boolean hashLinkedEqual = hashSet.equals(linkedHashSet);
        boolean hashTreeEqual = hashSet.equals(treeSet);
        boolean linkedTreeEqual = linkedHashSet.equals(treeSet);
        
        if (hashLinkedEqual && hashTreeEqual && linkedTreeEqual) {
            System.out.println("\nThe values printed from all objects are the same");
        } else {
            System.out.println("\nThe values printed from different objects are different");
            System.out.println("\nHashSet elements:");
            for (String element : hashSet) {
                System.out.print(element + ", ");
            }
            System.out.println("\nLinkedHashSet elements:");
            for (String element : linkedHashSet) {
                System.out.print(element + ", ");
            }
            System.out.println("\nTreeSet elements:");
            for (String element : treeSet) {
                System.out.print(element + ", ");
            }
        }
    }

    public static void main(String[] args) {
        Colors colors = new Colors();
        colors.addElements();
        colors.printElements();
        colors.compareElements();
    }     
}
