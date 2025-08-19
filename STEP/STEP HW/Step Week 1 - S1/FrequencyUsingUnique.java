import java.util.Scanner;
public class FrequencyUsingUnique {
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
    public static char[] uniqueCharacters(String str) {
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
    public static String[][] characterFrequency(String str) {
        int[] freq = new int[256];
        int length = findLength(str);
        for(int i=0;i<length;i++) freq[str.charAt(i)]++;
        char[] uniqueChars = uniqueCharacters(str);
        String[][] result = new String[uniqueChars.length][2];
        for(int i=0;i<uniqueChars.length;i++) {
            char c = uniqueChars[i];
            result[i][0] = String.valueOf(c);
            result[i][1] = String.valueOf(freq[c]);
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[][] freqArray = characterFrequency(input);
        for(int i=0;i<freqArray.length;i++)
            System.out.println(freqArray[i][0]+": "+freqArray[i][1]);
        sc.close();
    }
}
