import java.util.Scanner;

public class AlpabetVowel {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Alphabet letter:");
        String input = sc.nextLine();

        // Check input length and validity
        if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
            System.out.println("Invalid input. Please enter a single alphabet.");
        } else {
            char ch = Character.toLowerCase(input.charAt(0)); // Convert to lowercase for comparison

            // Check if the input character is a vowel
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println(input + " is a vowel.");
            } else {
                System.out.println(input + " is a consonant.");
            }
        }



        sc.close();
    }
}
