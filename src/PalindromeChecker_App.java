import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class PalindromeChecker_App {
    private static final String APP_NAME = "Palindrome Checker App";
    private static final String APP_VERSION = "Version 1.0";


    public static void main(String[] args) {



        String input = "civic";


        Queue<Character> queue = new LinkedList<>();


        Stack<Character> stack = new Stack<>();


        for (char c : input.toCharArray()) {
            queue.add(c);     // Enqueue (FIFO)
            stack.push(c);    // Push (LIFO)
        }


        boolean isPalindrome = true;


        while (!queue.isEmpty()) {

            if (!queue.remove().equals(stack.pop())) {
                isPalindrome = false;
                break;
            }
        }


        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}