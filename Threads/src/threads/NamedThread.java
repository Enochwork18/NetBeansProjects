/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package threads;

/**
 *
 * @author Bismark Enoch
 */
public class NamedThread {
    
    public class Thread extends NamedThread{
        String name;
       }
        public void run(){
            int count = 0;
            while (count <=3){
                System.out.println(Thread.activeCount());
                name=Thread.currentThread().getName();
                count++;
                System.out.println(name);
                if(name.equals("Thread1"))
                    System.out.println("Marimba");
                else
                    System.out.println("Jini");
            }
        }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        NamedThread objNamedThread = new NamedThread();
        objNamedThread.setName("Thread1");
        System.out.println(Thread.currentThread().isAlive());
        System.out.println(objNamedThread.isAlive());
        objNamedThread.start();
        System.out.println(Thread.currentThread().isAlive());
        // TODO code application logic here
    }
    
}

