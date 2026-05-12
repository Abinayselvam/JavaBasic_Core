import java.util.Random;
import java.util.Scanner;

public class HeadTail {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of spine:");
        int n=sc.nextInt();

        //Validation
        if(n<=0)
        {
            System.out.println("Invalid input.Enter the valid Input(should be in positive)");
        }

        Random random=new Random();
        int head=0;
        int tail=0;
        for(int i=0;i<n;i++)
        {
            double result=random.nextDouble();
            if(result<0.5)
            {
                head++;
            }
            else {
                tail++;
            }

        }
        double headPercentage=(head*100.0)/n;
        double tailPercentage=(tail*100.0)/n;

        System.out.println("Head "+head+" Percentage "+headPercentage);
        System.out.println("Tail "+tail+" Percentage "+tailPercentage);
        sc.close();
    }
}
