import java.util.Scanner;
public class SplitText {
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
        String[] words = new String[spaceCount + 1];
        int start = 0;
        for(int i=0;i<=spaceCount;i++) {
            int end = (i < spaceCount) ? spaceIndexes[i] : length;
            StringBuilder sb = new StringBuilder();
            for(int j=start;j<end;j++) sb.append(str.charAt(j));
            words[i] = sb.toString();
            start = end + 1;
        }
        return words;
    }
    public static boolean compareArrays(String[] arr1, String[] arr2) {
        if(arr1.length != arr2.length) return false;
        for(int i=0;i<arr1.length;i++) if(!arr1[i].equals(arr2[i])) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] userSplit = splitWords(input);
        String[] builtInSplit = input.split(" ");
        System.out.println("Words using user-defined method:");
        for(String word : userSplit) System.out.println(word);
        System.out.println("Words using built-in split():");
        for(String word : builtInSplit) System.out.println(word);
        System.out.println("Arrays are equal: " + compareArrays(userSplit, builtInSplit));

        sc.close();
    }
}
