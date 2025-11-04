/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proper;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class Proper {
    static public void printValue(Locale currentLocale){
        Integer value = new Integer(123456);
        Double amt = new Double(345986.2456);
        NumberFormat numFormatObj;
        String valueDisplay;
        String amtDisplay;
        numFormatObj = NumberFormat.getNumberInstance(currentLocale);
        valueDisplay = numFormatObj.format(value);
        amtDisplay = numFormatObj.format(amt);
        System.out.println(valueDisplay + " " + currentLocale.toString());
        System.out.println(amtDisplay + " " + currentLocale.toString());
    }

    public static void main(String[] args) {
        // French
        Locale french = new Locale("fr", "FR");
        ResourceBundle rbFrench = ResourceBundle.getBundle("proper/Bundle", french);
        System.out.println("French:");
        System.out.println(rbFrench.getString("greeting"));

        // English
        Locale english = new Locale("en", "US");
        ResourceBundle rbEnglish = ResourceBundle.getBundle("proper/Bundle", english);
        System.out.println("\nEnglish:");
        System.out.println(rbEnglish.getString("greeting"));

        // Spanish
        Locale spanish = new Locale("es", "ES");
        ResourceBundle rbSpanish = ResourceBundle.getBundle("proper/Bundle", spanish);
        System.out.println("\nSpanish:");
        System.out.println(rbSpanish.getString("greeting"));

        // German
        Locale german = new Locale("de", "DE");
        ResourceBundle rbGerman = ResourceBundle.getBundle("proper/Bundle", german);
        System.out.println("\nGerman:");
        System.out.println(rbGerman.getString("greeting"));

        // Italian
        Locale italian = new Locale("it", "IT");
        ResourceBundle rbItalian = ResourceBundle.getBundle("proper/Bundle", italian);
        System.out.println("\nItalian:");
        System.out.println(rbItalian.getString("greeting"));

         // Russian
        Locale russian = new Locale("ru", "RU");
        ResourceBundle rbRussian = ResourceBundle.getBundle("proper/Bundle", russian);
        System.out.println("\nRussian:");
        System.out.println(rbRussian.getString("greeting"));
        
        // Japanese
        Locale japanese = new Locale("ja", "JP");
        ResourceBundle rbJapanese = ResourceBundle.getBundle("proper/Bundle", japanese);
        System.out.println("\nJapanese:");
        System.out.println(rbJapanese.getString("greeting"));

    }
}
