/*
 * Name:
 * Description:
 * Created by:
 * Last edited:
 */
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Three practice problems, each solved with a recursive method.
 *
 * @author Mr Kowalczewski
 */
public class RecursionDrills {

    /**
     * Reads the inputs, calls each method, and prints the results.
     * This method is finished. Don't change it.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        int a = Integer.parseInt(sc.nextLine().trim());
        int b = Integer.parseInt(sc.nextLine().trim());

        // the last line is the list, numbers separated by spaces
        ArrayList<Integer> numbers = new ArrayList<>();
        for (String part : sc.nextLine().trim().split(" ")) {
            numbers.add(Integer.parseInt(part));
        }

        // save the list as text first, in case sumList empties it
        String listText = numbers.toString();

        System.out.println("sumUpTo(" + n + ") = " + sumUpTo(n));
        System.out.println("multiply(" + a + ", " + b + ") = " + multiply(a, b));
        System.out.println("sumList(" + listText + ") = " + sumList(numbers));
    }

    /**
     * Adds up every whole number from 1 to n.
     * sumUpTo(5) returns 15 (5 + 4 + 3 + 2 + 1).
     *
     * Precondition: n is at least 1.
     *
     * @param n the number to add up to
     * @return 1 + 2 + ... + n
     */
    public static int sumUpTo(int n) {
        return 0;    // replace this line
    }

    /**
     * Multiplies two numbers using only addition: a added to itself b times.
     * multiply(4, 3) returns 12 (4 + 4 + 4). multiply(4, 0) returns 0.
     *
     * Precondition: b is at least 0.
     *
     * @param a the number to add
     * @param b how many times to add it
     * @return a * b
     */
    public static int multiply(int a, int b) {
        return 0;    // replace this line
    }

    /**
     * Adds up every number in the list. An empty list adds up to 0.
     * For the list [10, 20, 30], sumList returns 60.
     *
     * @param list the numbers to add
     * @return the total of every number in the list
     */
    public static int sumList(ArrayList<Integer> list) {
        return 0;    // replace this line
    }
}
