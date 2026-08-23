package StackJava;
import java.util.*;

public class Main {

    // =========================================================
    // 1. Implement Stack using Array
    // =========================================================

    static class ArrayStack {

        int[] stack;
        int top = -1;

        ArrayStack(int size) {
            stack = new int[size];
        }

        void push(int value) {

            if (top == stack.length - 1) {
                System.out.println("Stack Overflow");
                return;
            }

            stack[++top] = value;
        }

        int pop() {

            if (top == -1) {
                System.out.println("Stack Underflow");
                return -1;
            }

            return stack[top--];
        }

        int peek() {

            if (top == -1) {
                return -1;
            }

            return stack[top];
        }

        boolean isEmpty() {
            return top == -1;
        }
    }


    // =========================================================
    // 2. Implement Stack using Linked List
    // =========================================================

    static class StackNode {

        int data;
        StackNode next;

        StackNode(int data) {
            this.data = data;
        }
    }

    static class LinkedListStack {

        StackNode top;

        void push(int value) {

            StackNode newNode =
                    new StackNode(value);

            newNode.next = top;
            top = newNode;
        }

        int pop() {

            if (top == null) {
                System.out.println("Stack Underflow");
                return -1;
            }

            int value = top.data;

            top = top.next;

            return value;
        }

        int peek() {

            if (top == null) {
                return -1;
            }

            return top.data;
        }

        boolean isEmpty() {
            return top == null;
        }
    }


    // =========================================================
    // 3. Reverse String using Stack
    // =========================================================

    static String reverseString(String str) {

        Stack<Character> stack =
                new Stack<>();

        for (char ch : str.toCharArray()) {
            stack.push(ch);
        }

        StringBuilder result =
                new StringBuilder();

        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }


    // =========================================================
    // 4. Check Balanced Parentheses
    // =========================================================

    static boolean isBalanced(String str) {

        Stack<Character> stack =
                new Stack<>();

        for (char ch : str.toCharArray()) {

            // Opening brackets
            if (ch == '('
                    || ch == '{'
                    || ch == '[') {

                stack.push(ch);
            }

            // Closing brackets
            else if (ch == ')'
                    || ch == '}'
                    || ch == ']') {

                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if (ch == ')' && top != '(') {
                    return false;
                }

                if (ch == '}' && top != '{') {
                    return false;
                }

                if (ch == ']' && top != '[') {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }


    // =========================================================
    // 5. Next Greater Element
    // =========================================================

    static int[] nextGreaterElement(int[] arr) {

        int[] result =
                new int[arr.length];

        Arrays.fill(result, -1);

        Stack<Integer> stack =
                new Stack<>();

        for (int i = arr.length - 1;
             i >= 0;
             i--) {

            while (!stack.isEmpty()
                    && stack.peek() <= arr[i]) {

                stack.pop();
            }

            if (!stack.isEmpty()) {
                result[i] = stack.peek();
            }

            stack.push(arr[i]);
        }

        return result;
    }


    // =========================================================
    // 6. Next Smaller Element
    // =========================================================

    static int[] nextSmallerElement(int[] arr) {

        int[] result =
                new int[arr.length];

        Arrays.fill(result, -1);

        Stack<Integer> stack =
                new Stack<>();

        for (int i = arr.length - 1;
             i >= 0;
             i--) {

            while (!stack.isEmpty()
                    && stack.peek() >= arr[i]) {

                stack.pop();
            }

            if (!stack.isEmpty()) {
                result[i] = stack.peek();
            }

            stack.push(arr[i]);
        }

        return result;
    }


    // =========================================================
    // 7. Min Stack
    // =========================================================

    static class MinStack {

        Stack<Integer> stack =
                new Stack<>();

        Stack<Integer> minStack =
                new Stack<>();

        void push(int value) {

            stack.push(value);

            if (minStack.isEmpty()
                    || value <= minStack.peek()) {

                minStack.push(value);
            }
        }

        int pop() {

            if (stack.isEmpty()) {
                return -1;
            }

            int value = stack.pop();

            if (value == minStack.peek()) {
                minStack.pop();
            }

            return value;
        }

        int top() {

            if (stack.isEmpty()) {
                return -1;
            }

            return stack.peek();
        }

        int getMin() {

            if (minStack.isEmpty()) {
                return -1;
            }

            return minStack.peek();
        }
    }


    // =========================================================
    // 8. Evaluate Postfix Expression
    // =========================================================

    static int evaluatePostfix(String expression) {

        Stack<Integer> stack =
                new Stack<>();

        String[] tokens =
                expression.split(" ");

        for (String token : tokens) {

            // Number
            if (isNumber(token)) {

                stack.push(
                        Integer.parseInt(token)
                );
            }

            // Operator
            else {

                int second = stack.pop();
                int first = stack.pop();

                int result = 0;

                switch (token) {

                    case "+":
                        result = first + second;
                        break;

                    case "-":
                        result = first - second;
                        break;

                    case "*":
                        result = first * second;
                        break;

                    case "/":
                        result = first / second;
                        break;
                }

                stack.push(result);
            }
        }

        return stack.pop();
    }


    static boolean isNumber(String str) {

        try {
            Integer.parseInt(str);
            return true;

        } catch (NumberFormatException e) {
            return false;
        }
    }


    // =========================================================
    // 9. Infix to Postfix
    // =========================================================

    static String infixToPostfix(String expression) {

        Stack<Character> stack =
                new Stack<>();

        StringBuilder result =
                new StringBuilder();

        for (char ch : expression.toCharArray()) {

            // Operand
            if (Character.isLetterOrDigit(ch)) {

                result.append(ch);
            }

            // Opening bracket
            else if (ch == '(') {

                stack.push(ch);
            }

            // Closing bracket
            else if (ch == ')') {

                while (!stack.isEmpty()
                        && stack.peek() != '(') {

                    result.append(stack.pop());
                }

                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            // Operator
            else {

                while (!stack.isEmpty()
                        && stack.peek() != '('
                        && precedence(stack.peek())
                        >= precedence(ch)) {

                    result.append(stack.pop());
                }

                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {

            result.append(stack.pop());
        }

        return result.toString();
    }


    static int precedence(char operator) {

        switch (operator) {

            case '+':
            case '-':
                return 1;

            case '*':
            case '/':
                return 2;

            case '^':
                return 3;
        }

        return -1;
    }


    // =========================================================
    // 10. Largest Rectangle in Histogram
    // =========================================================

    static int largestRectangle(int[] heights) {

        Stack<Integer> stack =
                new Stack<>();

        int maxArea = 0;

        for (int i = 0;
             i <= heights.length;
             i++) {

            int currentHeight;

            if (i == heights.length) {
                currentHeight = 0;
            } else {
                currentHeight = heights[i];
            }

            while (!stack.isEmpty()
                    && currentHeight
                    < heights[stack.peek()]) {

                int height =
                        heights[stack.pop()];

                int width;

                if (stack.isEmpty()) {

                    width = i;

                } else {

                    width =
                            i - stack.peek() - 1;
                }

                int area =
                        height * width;

                maxArea =
                        Math.max(
                                maxArea,
                                area
                        );
            }

            stack.push(i);
        }

        return maxArea;
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== STACK PROGRAMS ==========\n"
        );


        // -----------------------------------------------------
        // 1. Stack using Array
        // -----------------------------------------------------

        ArrayStack arrayStack =
                new ArrayStack(5);

        arrayStack.push(10);
        arrayStack.push(20);
        arrayStack.push(30);

        System.out.println(
                "1. Array Stack Peek: "
                        + arrayStack.peek()
        );

        System.out.println(
                "   Array Stack Pop: "
                        + arrayStack.pop()
        );


        // -----------------------------------------------------
        // 2. Stack using Linked List
        // -----------------------------------------------------

        LinkedListStack linkedStack =
                new LinkedListStack();

        linkedStack.push(100);
        linkedStack.push(200);
        linkedStack.push(300);

        System.out.println(
                "2. Linked List Stack Peek: "
                        + linkedStack.peek()
        );

        System.out.println(
                "   Linked List Stack Pop: "
                        + linkedStack.pop()
        );


        // -----------------------------------------------------
        // 3. Reverse String using Stack
        // -----------------------------------------------------

        String str =
                "HELLO";

        System.out.println(
                "3. Reversed String: "
                        + reverseString(str)
        );


        // -----------------------------------------------------
        // 4. Balanced Parentheses
        // -----------------------------------------------------

        String brackets =
                "{[()]}";

        System.out.println(
                "4. Balanced Parentheses: "
                        + isBalanced(brackets)
        );


        // -----------------------------------------------------
        // 5. Next Greater Element
        // -----------------------------------------------------

        int[] arr1 = {
                4, 5, 2, 10, 8
        };

        int[] greater =
                nextGreaterElement(arr1);

        System.out.println(
                "5. Next Greater Element: "
                        + Arrays.toString(greater)
        );


        // -----------------------------------------------------
        // 6. Next Smaller Element
        // -----------------------------------------------------

        int[] arr2 = {
                4, 8, 5, 2, 25
        };

        int[] smaller =
                nextSmallerElement(arr2);

        System.out.println(
                "6. Next Smaller Element: "
                        + Arrays.toString(smaller)
        );


        // -----------------------------------------------------
        // 7. Min Stack
        // -----------------------------------------------------

        MinStack minStack =
                new MinStack();

        minStack.push(5);
        minStack.push(3);
        minStack.push(7);
        minStack.push(2);

        System.out.println(
                "7. Min Stack Minimum: "
                        + minStack.getMin()
        );

        minStack.pop();

        System.out.println(
                "   Min After Pop: "
                        + minStack.getMin()
        );


        // -----------------------------------------------------
        // 8. Evaluate Postfix
        // -----------------------------------------------------

        String postfix =
                "2 3 1 * + 9 -";

        System.out.println(
                "8. Postfix Result: "
                        + evaluatePostfix(postfix)
        );


        // -----------------------------------------------------
        // 9. Infix to Postfix
        // -----------------------------------------------------

        String infix =
                "A+B*(C-D)";

        System.out.println(
                "9. Infix: "
                        + infix
        );

        System.out.println(
                "   Postfix: "
                        + infixToPostfix(infix)
        );


        // -----------------------------------------------------
        // 10. Largest Rectangle in Histogram
        // -----------------------------------------------------

        int[] heights = {
                2, 1, 5, 6, 2, 3
        };

        System.out.println(
                "10. Largest Rectangle Area: "
                        + largestRectangle(heights)
        );
    }
}
