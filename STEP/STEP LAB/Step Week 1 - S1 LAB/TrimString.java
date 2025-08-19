import java.util.Scanner;
public class TrimString {
    public static int[] findTrimIndexes(String str) {
        int length = 0;
        try {
            while(true) {
                str.charAt(length);
                length++;
            }
        } catch(StringIndexOutOfBoundsException e) {}
        int start = 0, end = length - 1;
        while(start < length && str.charAt(start) == ' ') start++;
        while(end >= 0 && str.charAt(end) == ' ') end--;
        return new int[]{start, end};
    }
    public static String substringCharAt(String str, int start, int end) {
        StringBuilder sb = new StringBuilder();
        for(int i=start;i<=end;i++) sb.append(str.charAt(i));
        return sb.toString();
    }
    public static boolean compareStrings(String str1, String str2) {
        int length1 = 0, length2 = 0;
        try {
            while(true) { str1.charAt(length1); length1++; }
        } catch(StringIndexOutOfBoundsException e) {}
        try {
            while(true) { str2.charAt(length2); length2++; }
        } catch(StringIndexOutOfBoundsException e) {}
        if(length1 != length2) return false;
        for(int i=0;i<length1;i++) if(str1.charAt(i)!=str2.charAt(i)) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        int[] indexes = findTrimIndexes(input);
        String trimmedCustom = substringCharAt(input, indexes[0], indexes[1]);
        String trimmedBuiltIn = input.trim();
        System.out.println("Trimmed using charAt(): '" + trimmedCustom + "'");
        System.out.println("Trimmed using trim():    '" + trimmedBuiltIn + "'");
        System.out.println("Strings are equal: " + compareStrings(trimmedCustom, trimmedBuiltIn));
        sc.close();
    }
}
