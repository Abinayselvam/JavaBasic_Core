package Functional_Program;

import java.util.Scanner;

public class Distance {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of x: ");
        int x = sc.nextInt();

        System.out.print("Enter value of y: ");
        int y = sc.nextInt();

        // Using Math.pow as required
        double distance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));

        System.out.println("Euclidean Distance from" +"("+x+","+y+")"+ "=" + distance);

        sc.close();

    }
}
