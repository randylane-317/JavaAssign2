import java.util.Scanner;

public class Assignment2 {

    public static boolean isValid(long number) {
        int size = getSize(number);
        if (size < 13 || size > 16) {
            return false;
        }
        boolean prefixOk =
                prefixMatched(number, 4) ||
                prefixMatched(number, 5) ||
                prefixMatched(number, 37) ||
                prefixMatched(number, 6);

        if (!prefixOk) {
            return false;
        }
        int total = sumOfDoubleEvenPlace(number) + sumOfOddPlace(number);
        return total % 10 == 0;
    }

    //Get the result from Step 2
    public static int sumOfDoubleEvenPlace(long number) {
        int sum = 0;
        int position = 1; 

        while (number > 0) {
            int digit = (int)(number % 10);

            // Even place from right (2,4,6,...) gets doubled
            if (position % 2 == 0) {
                sum += getDigit(digit * 2);
            }

            number /= 10;
            position++;
        }

        return sum;
    }

    // Return this number if it is a single digit, otherwise return the sum of the two digits
    public static int getDigit(int number) {
        if (number < 10) {
            return number;
        }
        return (number / 10) + (number % 10);
    }

    /** Return sum of odd-place digits in number */
    public static int sumOfOddPlace(long number) {
        int sum = 0;
        int position = 1; 

        while (number > 0) {
            int digit = (int)(number % 10);
            if (position % 2 == 1) {
                sum += digit;
            }

            number /= 10;
            position++;
        }

        return sum;
    }

    // Return true if the number d is a prefix for number
    public static boolean prefixMatched(long number, int d) {
        int dSize = getSize(d);
        return getPrefix(number, dSize) == d;
    }
    public static int getSize(long d) {
        int count = 0;

        if (d == 0) return 1;

        while (d > 0) {
            count++;
            d /= 10;
        }
        return count;
    }
    public static long getPrefix(long number, int k) {
        int size = getSize(number);
        if (size <= k) {
            return number;
        }

        long result = number;
        for (int i = 0; i < size - k; i++) {
            result /= 10;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a credit card number as a long integer: ");
        long number = input.nextLong();

        if (isValid(number)) {
            System.out.println(number + " is valid");
        } else {
            System.out.println(number + " is invalid");
        }

        input.close();
    }
}