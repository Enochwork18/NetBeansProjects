package pkgclass.pkg14;

abstract class Person{
       
        String name;
        int age;
        String gender;

        Person(String n,  int a,  String g){
           name= n;
           age= a;
           gender=g;
        }

        void displayDetails(){
           System.out.println( name +" "+ age +" "+ gender);
        }
          abstract void isEmployed();
    }
  
class Employee extends Person{
    int Salary;
    String role;
    String id;
    String naume;
    int salary;
    float commission;
    float sales;
    int overtime;
            
    Employee(String n,int a,String g, int s, String r){
      super(n,a,g);
      Salary = s;
      role = r;
  }
    void Myinfo(){
         super.displayDetails();
       System.out.println("Salary" + Salary + "role" + role);
    }
    void calcCommission(float sales){
        if(sales>10000)
        {
            commission = Salary *20/100;
         System.out.println(commission);
        }else{
            commission = 0;
             System.out.println(commission);
    }
    }
     void calcCommission(int overtime){
       if(overtime>8)
       {
        commission = salary/30;
        System.out.println(commission);
       }else{
        commission=0;
        
       }
  }
     void action(){
         System.out.println("I work and get paid and I eat and live");
     }
     void isEmployed(){
         System.out.println("True");
     };    
}
public class CLass14 {
  
    public static void main(String[] args) {
        Employee emp = new  Employee("david", 19 , "male", 5000, "Developer");
        System.out.println( emp.name);
        emp.displayDetails();
        emp.Myinfo();
        emp.calcCommission(10);
        emp.calcCommission(2000000f);
        emp.action();
        emp.isEmployed();
        Person P1=new Employee("david", 19 , "male", 5000, "Developer");
    }
    
}
