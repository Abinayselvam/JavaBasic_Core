import java.util.Scanner;

// Java Program to Swap Two Numbers
public class SwapNumbers {

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the two number for swap:");
        int num1=sc.nextInt();
        int num2= sc.nextInt();
        System.out.println("Before Swap \n Num1="+num1+" Num2="+num2);
        int temp;
        temp=num1;
        num1=num2;
        num2=temp;
        System.out.println("After Swaping\n Num1="+num1+" Num2="+num2);

    }

}
