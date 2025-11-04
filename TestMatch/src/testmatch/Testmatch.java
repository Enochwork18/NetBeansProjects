/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testmatch;

public class Testmatch extends Game {
     @Override
        public double calculateIncome(String numGames){
            int games = Integer.parseInt(numGames);
            double income = games * 200;
            return income;
 }
        
     @Override
        public double calculateBonus(String performance,String grade){
            double bonus = 0.0;
            if (performance.equals("good")&& grade.equals("A")){
                bonus = 1000.0;
            }else if (performance.equals("best")&& grade.equals("B")){
                bonus = 500.0;
            }
            return bonus;
        }
    public static void main(String[] args) {
        Testmatch testmatch = new Testmatch();
        
        double income = testmatch.calculateIncome("5");
        System.out.println("Income from test matches: $" + income);
        
        double bonus = testmatch.calculateBonus("good", "A");
        System.out.println("Bonus for performance : $" + bonus);
    }
   }

