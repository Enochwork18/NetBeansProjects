/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package worldcup;

public class WorldCup extends Game {
     @Override
        public double calculateIncome(String numGames){
            int games = Integer.parseInt(numGames);
            double income = games * 500;
            return income;
 }
        
     @Override
        public double calculateBonus(String performance,String grade){
            double bonus = 0.0;
            if (performance.equals("good")&& grade.equals("A+")){
                bonus = 2000.0;
            }else if (performance.equals("best")&& grade.equals("A")){
                bonus = 1500.0;
            }
            return bonus;
        }
    public static void main(String[] args) {
        WorldCup worldCup = new WorldCup();
        
        double income = worldCup.calculateIncome("8");
        System.out.println("Income from World Cup game: $" + income);
        
        double bonus = worldCup.calculateBonus("good", "A+");
        System.out.println("Bonus for exceptional performance : $" + bonus);
    }
   }
