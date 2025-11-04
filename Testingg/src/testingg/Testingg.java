/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testingg;
 package testing;

public class Testing {
    interface ToyTesting {
        void moveObject();
        void stopObject();
        void startObject();
        void turnObject();
    }

    static class Toy implements ToyTesting {
        private String id;
        private String name;
        private double price;
        private String color;
        private String type;

        public Toy(String id, String name, double price, String color, String type) {
            this.id = id;
            this.name = name;
            this.color = color;
            this.price = price;
            this.type = type;
        }

        public void displayToyDetails() {
            System.out.println("Toy ID:" + id);
            System.out.println("Name:" + name);
            System.out.println("Price:$" + price);
            System.out.println("Color:" + color);
            System.out.println("Type:" + type);
        }

        @Override
        public void moveObject() {
            System.out.println("Toy is moving.");
        }

        @Override
        public void stopObject() {
            System.out.println("Toy has stopped.");
        }

        @Override
        public void startObject() {
            System.out.println("Toy has started.");
        }

        @Override
        public void turnObject() {
            System.out.println("Toy is turning.");
        }
    }

    static class Order {
        private String orderId;
        private int quantity;
        private double payableAmount;

        public Order(String orderId, int quantity, double payableAmount) {
            this.orderId = orderId;
            this.quantity = quantity;
            this.payableAmount = payableAmount;
        }

        public void displayOrderDetails() {
            System.out.println("Order ID:" + orderId);
            System.out.println("Quantity:" + quantity);
            System.out.println("Payable Amount:$" + payableAmount);
        }

        static class Stock {
            private static int getStock(String toyId) {
                return 60;
            }
        }
    }

        /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Toy toy = new Toy("54321", "Race car Toy", 99.99, "Blue", "Race car");
        Order order = new Order("60978", 3, 40.99);
        toy.displayToyDetails();
        order.displayOrderDetails();
        toy.moveObject();
        toy.startObject();
        toy.turnObject();
        toy.stopObject();

        int availableStock = Order.Stock.getStock("54321");
        System.out.println("Available stock for Toy ID 54321: " + availableStock);
        // TODO code application logic here
    }
}
