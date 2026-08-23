public class Main {

    // =========================================================
    // 1. Print numbers from 1 to N
    // =========================================================

    static void print1ToN(int n) {

        if (n == 0) {
            return;
        }

        print1ToN(n - 1);

        System.out.print(n + " ");
    }


    // =========================================================
    // 2. Print numbers from N to 1
    // =========================================================

    static void printNTo1(int n) {

        if (n == 0) {
            return;
        }

        System.out.print(n + " ");

        printNTo1(n - 1);
    }


    // =========================================================
    // 3. Find Factorial
    // =========================================================

    static int factorial(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }


    // =========================================================
    // 4. Find Fibonacci
    // =========================================================

    static int fibonacci(int n) {

        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1)
                + fibonacci(n - 2);
    }


    // =========================================================
    // 5. Calculate Power
    // =========================================================

    static int power(int base, int exponent) {

        if (exponent == 0) {
            return 1;
        }

        return base * power(
                base,
                exponent - 1
        );
    }


    // =========================================================
    // 6. Sum of Digits
    // =========================================================

    static int sumOfDigits(int n) {

        if (n == 0) {
            return 0;
        }

        return (n % 10)
                + sumOfDigits(n / 10);
    }


    // =========================================================
    // 7. Reverse a Number
    // =========================================================

    static int reverseNumber(
            int n,
            int reverse) {

        if (n == 0) {
            return reverse;
        }

        int digit = n % 10;

        reverse =
                reverse * 10 + digit;

        return reverseNumber(
                n / 10,
                reverse
        );
    }


    // =========================================================
    // 8. Check Palindrome using Recursion
    // =========================================================

    static boolean isPalindrome(
            String str,
            int left,
            int right) {

        if (left >= right) {
            return true;
        }

        if (str.charAt(left)
                != str.charAt(right)) {

            return false;
        }

        return isPalindrome(
                str,
                left + 1,
                right - 1
        );
    }


    // =========================================================
    // 9. Find GCD using Recursion
    // =========================================================

    static int gcd(int a, int b) {

        if (b == 0) {
            return a;
        }

        return gcd(
                b,
                a % b
        );
    }


    // =========================================================
    // 10. Binary Search using Recursion
    // =========================================================

    static int binarySearch(
            int[] arr,
            int left,
            int right,
            int target) {

        if (left > right) {
            return -1;
        }

        int mid =
                left + (right - left) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        if (target < arr[mid]) {

            return binarySearch(
                    arr,
                    left,
                    mid - 1,
                    target
            );

        } else {

            return binarySearch(
                    arr,
                    mid + 1,
                    right,
                    target
            );
        }
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== RECURSION PROGRAMS ==========\n"
        );


        // -----------------------------------------------------
        // 1. Print 1 to N
        // -----------------------------------------------------

        int n1 = 5;

        System.out.print(
                "1. Numbers 1 to N: "
        );

        print1ToN(n1);

        System.out.println();


        // -----------------------------------------------------
        // 2. Print N to 1
        // -----------------------------------------------------

        int n2 = 5;

        System.out.print(
                "2. Numbers N to 1: "
        );

        printNTo1(n2);

        System.out.println();


        // -----------------------------------------------------
        // 3. Factorial
        // -----------------------------------------------------

        int n3 = 5;

        System.out.println(
                "3. Factorial of "
                        + n3
                        + ": "
                        + factorial(n3)
        );


        // -----------------------------------------------------
        // 4. Fibonacci
        // -----------------------------------------------------

        int n4 = 7;

        System.out.println(
                "4. Fibonacci at position "
                        + n4
                        + ": "
                        + fibonacci(n4)
        );


        // -----------------------------------------------------
        // 5. Power
        // -----------------------------------------------------

        int base = 2;
        int exponent = 5;

        System.out.println(
                "5. Power "
                        + base
                        + "^"
                        + exponent
                        + ": "
                        + power(
                                base,
                                exponent
                        )
        );


        // -----------------------------------------------------
        // 6. Sum of digits
        // -----------------------------------------------------

        int n6 = 12345;

        System.out.println(
                "6. Sum of Digits: "
                        + sumOfDigits(n6)
        );


        // -----------------------------------------------------
        // 7. Reverse number
        // -----------------------------------------------------

        int n7 = 12345;

        int reversed =
                reverseNumber(n7, 0);

        System.out.println(
                "7. Reverse of "
                        + n7
                        + ": "
                        + reversed
        );


        // -----------------------------------------------------
        // 8. Palindrome
        // -----------------------------------------------------

        String str =
                "madam";

        boolean palindrome =
                isPalindrome(
                        str,
                        0,
                        str.length() - 1
                );

        System.out.println(
                "8. Is Palindrome: "
                        + palindrome
        );


        // -----------------------------------------------------
        // 9. GCD
        // -----------------------------------------------------

        int a = 48;
        int b = 18;

        System.out.println(
                "9. GCD of "
                        + a
                        + " and "
                        + b
                        + ": "
                        + gcd(a, b)
        );


        // -----------------------------------------------------
        // 10. Binary Search
        // -----------------------------------------------------

        int[] arr = {
                10, 20, 30, 40, 50, 60, 70
        };

        int target = 50;

        int index =
                binarySearch(
                        arr,
                        0,
                        arr.length - 1,
                        target
                );

        System.out.println(
                "10. Binary Search Index of "
                        + target
                        + ": "
                        + index
        );
    }
}