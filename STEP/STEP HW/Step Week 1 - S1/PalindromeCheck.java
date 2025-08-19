import java.util.Scanner;

public class PalindromeCheck {

    public static boolean isPalindromeIterative(String str) {
        int start = 0;
        int end = str.length() - 1;
        while(start < end) {
            if(str.charAt(start) != str.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }
    public static boolean isPalindromeRecursive(String str, int start, int end) {
        if(start >= end) return true;
        if(str.charAt(start) != str.charAt(end)) return false;
        return isPalindromeRecursive(str, start + 1, end - 1);
    }
    public static boolean isPalindromeCharArray(String str) {
        int length = str.length();
        char[] original = str.toCharArray();
        char[] reverse = new char[length];
        for(int i=0;i<length;i++) reverse[i] = str.charAt(length - 1 - i);
        for(int i=0;i<length;i++) if(original[i] != reverse[i]) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        System.out.println("Iterative method: " + (isPalindromeIterative(input) ? "Palindrome" : "Not Palindrome"));
        System.out.println("Recursive method: " + (isPalindromeRecursive(input, 0, input.length() - 1) ? "Palindrome" : "Not Palindrome"));
        System.out.println("Character array method: " + (isPalindromeCharArray(input) ? "Palindrome" : "Not Palindrome"));
        sc.close();
    }
}
