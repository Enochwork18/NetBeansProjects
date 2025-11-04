/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main.p.followed.by.zero.or.more.q.s;

import java.util.regex.*;

/**
 *
 * @author Bismark Enoch
 */
public class MainPFollowedByZeroOrMoreQS {
    public static void main(String[] args) {
        String input = "pq";
         
        String pattern = "p(q*)";
         
        Pattern regex = Pattern.compile(pattern);
         
        Matcher matcher = regex.matcher(input);
         
        if(matcher.find()){
            System.out.println("Matched substring: " + matcher.group(0));
        } else{
            System.out.println("No match found.");
        }
    }
    
}
