import java.util.Scanner;
public class VowelsConsonants {
    public static String checkChar(char c) {
        if(c >= 'A' && c <= 'Z') c = (char)(c + 32);
        if(c >= 'a' && c <= 'z') {
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') return "Vowel";
            else return "Consonant";
        }
        return "Not a Letter";
    }
    public static int[] countVowelsConsonants(String str) {
        int vowels = 0, consonants = 0;
        int length = 0;
        try {
            while(true) {
                str.charAt(length);
                length++;
            }
        } catch(StringIndexOutOfBoundsException e) {}
        for(int i=0;i<length;i++) {
            String type = checkChar(str.charAt(i));
            if(type.equals("Vowel")) vowels++;
            else if(type.equals("Consonant")) consonants++;
        }
        return new int[]{vowels, consonants};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        int[] counts = countVowelsConsonants(input);
        System.out.println("Vowels: " + counts[0]);
        System.out.println("Consonants: " + counts[1]);
        sc.close();
    }
}
