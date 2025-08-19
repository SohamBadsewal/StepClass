import java.util.Scanner;
public class WordsAndLength {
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
    public static String[] splitWords(String str) {
        int length = findLength(str);
        int spaceCount = 0;
        for(int i=0;i<length;i++) if(str.charAt(i)==' ') spaceCount++;
        int[] spaceIndexes = new int[spaceCount];
        int index = 0;
        for(int i=0;i<length;i++) if(str.charAt(i)==' ') spaceIndexes[index++] = i;
        String[] words = new String[spaceCount+1];
        int start = 0;
        for(int i=0;i<=spaceCount;i++) {
            int end = (i<spaceCount)? spaceIndexes[i] : length;
            StringBuilder sb = new StringBuilder();
            for(int j=start;j<end;j++) sb.append(str.charAt(j));
            words[i] = sb.toString();
            start = end + 1;
        }
        return words;
    }
    public static String[][] wordsWithLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for(int i=0;i<words.length;i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] words = splitWords(input);
        String[][] table = wordsWithLengths(words);
        System.out.printf("%-20s %-10s\n", "Word", "Length");
        System.out.println("-------------------------------");
        for(int i=0;i<table.length;i++) {
            System.out.printf("%-20s %-10d\n", table[i][0], Integer.parseInt(table[i][1]));
        }
        sc.close();
    }
}
