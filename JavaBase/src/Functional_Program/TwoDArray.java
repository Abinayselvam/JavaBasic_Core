package Functional_Program;

import java.util.*;
import java.util.function.Function;

public class TwoDArray {

    public static void main(String[] args) {

        System.out.println("2D Array Parsing Demo");

        // Proper 2D input (rows separated by \n)
        String intInput = "1 2 3\n4 5 6";
        String doubleInput = "1.1 2.2 3.3\n4.4 5.5 6.6";
        String boolInput = "true false true\nfalse true false";

        int[][] intArray = parseInt2D(intInput);
        double[][] doubleArray = parseDouble2D(doubleInput);
        boolean[][] boolArray = parseBoolean2D(boolInput);

        System.out.println("\nInteger Array:");
        print2D(intArray);

        System.out.println("\nDouble Array:");
        print2D(doubleArray);

        System.out.println("\nBoolean Array:");
        print2D(boolArray);
    }

    // ================= GENERIC PARSER =================
    private static <T> List<T[]> parse2D(
            String input,
            Function<String, T> parser,
            java.util.function.IntFunction<T[]> arraySupplier) {

        List<T[]> result = new ArrayList<>();

        String[] rows = input.split("\\n");

        for (String row : rows) {
            if (row.trim().isEmpty()) continue;

            String[] tokens = row.trim().split("\\s+|,");
            T[] arr = arraySupplier.apply(tokens.length);

            for (int i = 0; i < tokens.length; i++) {
                arr[i] = parser.apply(tokens[i]);
            }

            result.add(arr);
        }

        return result;
    }

    // ================= TYPE-SPECIFIC METHODS =================

    public static int[][] parseInt2D(String input) {
        List<Integer[]> list = parse2D(input, Integer::parseInt, Integer[]::new);
        return list.stream()
                .map(row -> Arrays.stream(row).mapToInt(Integer::intValue).toArray())
                .toArray(int[][]::new);
    }

    public static double[][] parseDouble2D(String input) {
        List<Double[]> list = parse2D(input, Double::parseDouble, Double[]::new);
        return list.stream()
                .map(row -> Arrays.stream(row).mapToDouble(Double::doubleValue).toArray())
                .toArray(double[][]::new);
    }

    public static boolean[][] parseBoolean2D(String input) {
        List<Boolean[]> list = parse2D(input, Boolean::parseBoolean, Boolean[]::new);
        return list.stream()
                .map(row -> {
                    boolean[] arr = new boolean[row.length];
                    for (int i = 0; i < row.length; i++) {
                        arr[i] = row[i];
                    }
                    return arr;
                })
                .toArray(boolean[][]::new);
    }

    // ================= PRINT METHODS =================

    public static void print2D(int[][] array) {
        for (int[] row : array) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void print2D(double[][] array) {
        for (double[] row : array) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void print2D(boolean[][] array) {
        for (boolean[] row : array) {
            System.out.println(Arrays.toString(row));
        }
    }
}