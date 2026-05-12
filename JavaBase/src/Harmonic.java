import java.util.Scanner;

public class Harmonic {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num=sc.nextInt();
        double harmonic=0.0;
        for(int i=1;i<=num;i++)
        {
            harmonic+=1.0/i;
        }
        System.out.println("Harmonic Value H(" + num + ") = " + harmonic);
    }
}
