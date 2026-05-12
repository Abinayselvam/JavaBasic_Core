import java.util.Scanner;

public class Factors {
    public  static  void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num=sc.nextInt();
        if(num<=0)
        {
            System.out.println("No Prime for "+num);
            return;
        }
        System.out.print("Prime factors: ");

        // Factor out 2s first
        while (num % 2 == 0) {
            System.out.print(2 + " ");
            num /= 2;
        }

        // Check odd factors
        for (int i = 3; i * i <= num; i += 2) {
            while (num % i == 0) {
                System.out.print(i + " ");
                num /= i;
            }
        }

        // If remaining n is prime
        if (num > 2) {
            System.out.print(num);
        }
    }
}
