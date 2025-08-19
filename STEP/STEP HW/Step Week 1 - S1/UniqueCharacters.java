import java.util.Scanner;

public class UniqueCharacters {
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
    public static char[] findUniqueCharacters(String str) {
        int length = findLength(str);
        char[] temp = new char[length];
        int uniqueCount = 0;
        for(int i=0;i<length;i++) {
            char c = str.charAt(i);
            boolean isUnique = true;
            for(int j=0;j<uniqueCount;j++) {
                if(temp[j]==c) {
                    isUnique=false;
                    break;
                }
            }
            if(isUnique) temp[uniqueCount++]=c;
        }
        char[] result = new char[uniqueCount];
        for(int i=0;i<uniqueCount;i++) result[i]=temp[i];
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        char[] uniqueChars = findUniqueCharacters(input);
        for(char c:uniqueChars) System.out.print(c+" ");
        sc.close();
    }
}
