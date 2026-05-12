import java.util.Scanner;

public class PowerN {
    public static  void main(String[] args)
    {
        // Validate input presence
        if (args.length < 1) {
            System.out.println("Please provide value of N");
            return;
        }

        int N = Integer.parseInt(args[0]);

        // Validate range
        if (N < 0 || N >= 31) {
            System.out.println("Invalid input! Enter 0 <= N < 31");
            return;
        }

        int power = 1;

        for (int i = 0; i <= N; i++) {
            System.out.println("2^" + i + " = " + power);
            power = power * 2;
        }
    }
}
