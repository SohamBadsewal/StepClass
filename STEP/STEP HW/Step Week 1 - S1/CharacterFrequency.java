import java.util.Scanner;
public class CharacterFrequency {
    public static String[][] findFrequency(String str) {
        int[] freq = new int[256];
        int length = 0;
        try {
            while(true) {
                str.charAt(length);
                length++;
            }
        } catch(StringIndexOutOfBoundsException e) {}

        for(int i=0;i<length;i++) freq[str.charAt(i)]++;

        int uniqueCount = 0;
        for(int i=0;i<length;i++) if(freq[str.charAt(i)]>0) uniqueCount++;

        String[][] result = new String[uniqueCount][2];
        int index = 0;
        for(int i=0;i<length;i++) {
            char c = str.charAt(i);
            if(freq[c]>0) {
                result[index][0] = String.valueOf(c);
                result[index][1] = String.valueOf(freq[c]);
                freq[c] = 0;
                index++;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[][] freqArray = findFrequency(input);
        for(int i=0;i<freqArray.length;i++) {
            System.out.println(freqArray[i][0] + ": " + freqArray[i][1]);
        }
        sc.close();
    }
}
