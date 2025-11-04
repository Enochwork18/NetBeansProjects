/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dateandtime;

import java.time.*;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author Bismark Enoch
 */
public class DateandTime {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Clock defaultClock = Clock.systemUTC();
        System.out.println("Clock:" + defaultClock);
        Clock defaultClock2=Clock.systemDefaultZone();
        System.out.println("Clock:" + defaultClock2);
        
//        System.out.println("Clock: " + defaultClock);
                
        System.out.println(defaultClock.instant());
        System.out.println(defaultClock2.instant());
//        System.out.println(defaultClock.getNano());

        Duration d =Duration.between(LocalTime.NOON, LocalTime.MAX);
        System.out.println(d.get(ChronoUnit.SECONDS));
        
        Instant Ins = Instant.now();
         System.out.println(Ins);
         
        LocalDate sampleLocDaA=LocalDate.now();
        System.out.println(sampleLocDaA);
        
        LocalDate sampleLocDaB=LocalDate.of(2023, Month.SEPTEMBER, 12);
        System.out.println(sampleLocDaB);
        
        LocalDate Id =LocalDate.now();
        System.out.println(Id.getDayOfYear());
        System.out.println(Id.getDayOfMonth());
        System.out.println(Id.getDayOfWeek());
        System.out.println(Id.getDayOfYear());
        
        LocalDate today=LocalDate.now();
        LocalDate dateofBirth=LocalDate.of(1988,02, 13);
        
        MonthDay bday=MonthDay.of(dateofBirth.getMonth(),dateofBirth.getDayOfMonth());
        MonthDay currentMonthDay=MonthDay.from(today);
        if(currentMonthDay.equals(bday)){
            System.out.println("**Colorful Joyful BirthdayBuddy**");
        }
        else{
            System.out.println("Nope, today is not your B'day");
        }
        
//        System.out.println(Id.getoDay()); 

    LocalDateTime dateTime = LocalDateTime.of(2016, Month. FEBRUARY, 15, 18, 20);
    ZoneOffset sampleOffset = ZoneOffset.of("-07:00");
    OffsetDateTime date = OffsetDateTime.of(dateTime, sampleOffset);
     
    System.out.println("sample Display of Date and Time using time-zone offset:" + date);
     
    }
    
}
