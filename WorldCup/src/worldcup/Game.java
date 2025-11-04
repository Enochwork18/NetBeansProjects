/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package worldcup;

public abstract class Game {
        public abstract double calculateIncome(String numGames);
        public abstract double calculateBonus(String performance,String grade);
}
//
// class AustrallancricketboardGame extends Game{
//     @Override
//        public double calculateIncome(String numGames){
//            int games = Integer.parseInt(numGames);
//            double income = games * 100;
//            return income;
// }
//        
//     @Override
//        public double calculateBonus(String performance,String grade){
//            double bonus = 0.0;
//            if (performance.equals("good")&& grade.equals("A")){
//                bonus = 500.0;
//            }else if (performance.equals("best")&& grade.equals("B")){
//                bonus = 300.0;
//            }
//            return bonus;
//        }
//    public static void main(String[] args) {
//        AustrallancricketboardGame australlancricketboardGame = new AustrallancricketboardGame();
//        
//        double income = australlancricketboardGame.calculateIncome("10");
//        System.out.println("Income: $" + income);
//        
//        double bonus = australlancricketboardGame.calculateBonus("good", "A");
//        System.out.println("Bonus: $" + bonus);
//    }
//   }

