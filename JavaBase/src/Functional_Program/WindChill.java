package Functional_Program;

import java.util.Scanner;

public class WindChill {
   public static void main(String[] args)
   {
       Scanner sc = new Scanner(System.in);

       System.out.print("Enter temperature (t in Fahrenheit): ");
       double t = sc.nextDouble();

       System.out.print("Enter wind speed (v in mph): ");
       double v = sc.nextDouble();

       // Validate input range
       if (Math.abs(t) > 50 || v < 3 || v > 120) {
           System.out.println("Invalid input! Conditions not suitable for wind chill formula.");
           return;
       }

       // Wind chill calculation using Math.pow
       double w = 35.74
               + 0.6215 * t
               + (0.4275 * t - 35.75) * Math.pow(v, 0.16);

       System.out.println("Wind Chill = " + w);

       sc.close();
   }
}
