/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package demodatetime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.Duration;

/**
 *
 * @author Bismark Enoch
 */

public class DemoDateTime {
    private String cname;
    private LocalDate dob;
    private String policytype;
    private LocalDate policystart;

    public DemoDateTime(String cname, LocalDate dob, String policytype, LocalDate policystart) {
        this.cname = cname;
        this.dob = dob;
        this.policytype = policytype;
        this.policystart = policystart;
    }

    public void calculateAge() {
        LocalDate currentDate = LocalDate.now();
        Period age = Period.between(dob, currentDate);
        int customerAge = age.getYears();
        System.out.println("Customer age: " + customerAge + " years");
    }

    public void displayLoggedInUserDetails() {
        LocalDateTime loggedInDateTime = LocalDateTime.now();
        System.out.println("User: Logged in user: " + cname);
        System.out.println("Login date and time: " + loggedInDateTime);
    }

    public void calculatePolicyDuration() {
        LocalDate currentDate = LocalDate.now();
        Duration duration = Duration.between(policystart.atStartOfDay(), currentDate.atStartOfDay());
        long daysDifference = duration.toDays();
        System.out.println("Policy duration: " + daysDifference + " days");
    }
    
    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        LocalDate dob = LocalDate.of(2004, 02, 11);
        LocalDate policystart = LocalDate.of(2023, 9, 12);

        DemoDateTime demo = new DemoDateTime("Enoch", dob, "Life Insurance", policystart);

        demo.calculateAge();
        demo.displayLoggedInUserDetails();
        demo.calculatePolicyDuration();
    }
}
