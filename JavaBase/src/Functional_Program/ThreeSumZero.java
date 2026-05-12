package Functional_Program;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ThreeSumZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements (N): ");
        int n = sc.nextInt();

        if (n < 3) {
            System.out.println("Need at least 3 numbers");
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;
        Set<String> uniqueTriplets = new HashSet<>();

        // O(N^3)
        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {

                    if (arr[i] + arr[j] + arr[k] == 0) {

                        int[] temp = {arr[i], arr[j], arr[k]};
                        Arrays.sort(temp);

                        String triplet = temp[0] + "," + temp[1] + "," + temp[2];

                        if (!uniqueTriplets.contains(triplet)) {
                            uniqueTriplets.add(triplet);
                            count++;
                        }
                    }
                }
            }
        }

        System.out.println("Total Triplets: " + count);
        System.out.println("Triplets are:");

        for (String t : uniqueTriplets) {
            System.out.println(t);
        }

        sc.close();
    }
}
