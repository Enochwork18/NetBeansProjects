/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package player;

/**
 *
 * @author Bismark Enoch
 */
public class Player {
    private String name;
    private String grade;
    private int numMatchesPlayed;
    
    public Player(String name, String grade,int numMatchesPlayed){
        this.name = name;
        this.grade = grade;
        this.numMatchesPlayed = numMatchesPlayed;
}
    public void displayDetails(String matchType, String Performance){
        Game game;
        if(matchType.equalsIgnoreCase("Teat Match")){
            game =new TestMatch();
        }else{
            game = new Worldcup();
        }
        
        double income = game.calculateIncome(Integer.toString(numMatchesPlayed));
        double bonus = game.calculateBonus(Performance, grade);
        
        System.out.println("Player Name: " + name);
        System.out.println("Player Grade: " + grade);
        System.out.println("Number of Matches Played: " + numMatchesPlayed);
        System.out.println("Income: $" + income);
        System.out.println("Bonus: $" + bonus);
        
    }

    public static void main(String[] args) {
        Player player = new Player("BIsamrk Enoch", "A",20);
        player.displayDetails("World Cup", "good");
    }
    
}
