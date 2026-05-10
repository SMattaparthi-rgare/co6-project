package util;

import java.util.Scanner;

public class InputReader {

    private static final Scanner sc = new Scanner(System.in);

    // Read integer
    public static int readInt(String message) {
        System.out.print(message);
        return sc.nextInt();
    }

    // Read long
    public static long readLong(String message) {
        System.out.print(message);
        return sc.nextLong();
    }

    // Read double
    public static double readDouble(String message) {
        System.out.print(message);
        return sc.nextDouble();
    }

    // Read string (single token)
    public static String readString(String message) {
        System.out.print(message);
        return sc.next();
    }

    // Read full line (important for LCS, text inputs)
    public static String readLine(String message) {
        System.out.print(message);
        sc.nextLine(); // consume leftover newline
        return sc.nextLine();
    }

    // Close scanner (optional use at program end)
    public static void close() {
        sc.close();
    }
}