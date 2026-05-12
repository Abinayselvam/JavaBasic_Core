import java.util.Scanner;

public class QuotientReminder {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 number:");
        int dividend=sc.nextInt();
        int devisor=sc.nextInt();
        //critical check
        if(devisor==0)
        {
            System.out.println("Dividend by zero is not allowed");
            return;
        }
        int quotient=dividend/devisor;
        int reminder=dividend%devisor;
        System.out.println("Quotient: "+quotient);
        System.out.println("Reminder: "+reminder);
    }
}
