import java.util.Scanner;
public class StringLength {
    public static int findLength(String str) {
        int count = 0;
        try {
            while(true) {
                str.charAt(count);
                count++;
            }
        } catch(StringIndexOutOfBoundsException e) {}
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        int lengthWithoutMethod = findLength(input);
        int lengthWithMethod = input.length();
        System.out.println("Length without length(): " + lengthWithoutMethod);
        System.out.println("Length with length(): " + lengthWithMethod);
        sc.close();
    }
}
