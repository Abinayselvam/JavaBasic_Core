import java.util.Scanner;

public class Amstrong {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the three number:");
        double num1=sc.nextDouble();
        double num2= sc.nextDouble();
        double num3=sc.nextDouble();

        if(num1>=num2 && num1>=num3)
        {
            System.out.println("The largest Num is:"+num1);
        } else if (num2>=num1 && num2>=num3) {
            System.out.println("The largest Num is:"+num2);
        }
        else{
            System.out.println("The Largest numb is:"+num3);
        }

    }
}
