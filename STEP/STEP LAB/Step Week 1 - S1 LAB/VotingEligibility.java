import java.util.Scanner;
import java.util.Random;
public class VotingEligibility {
    public static int[] generateAges(int n) {
        Random rand = new Random();
        int[] ages = new int[n];
        for(int i=0;i<n;i++) ages[i] = 10 + rand.nextInt(90); // 10 to 99
        return ages;
    }
    public static String[][] checkVoting(int[] ages) {
        String[][] result = new String[ages.length][2];
        for(int i=0;i<ages.length;i++) {
            result[i][0] = String.valueOf(ages[i]);
            if(ages[i]<0) result[i][1] = "false";
            else if(ages[i]>=18) result[i][1] = "true";
            else result[i][1] = "false";
        }
        return result;
    }
    public static void displayTable(String[][] table) {
        System.out.printf("%-10s %-10s\n", "Age", "CanVote");
        System.out.println("-------------------");
        for(int i=0;i<table.length;i++)
            System.out.printf("%-10s %-10s\n", table[i][0], table[i][1]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ages = new int[10];
        for(int i=0;i<10;i++) {
            System.out.print("Enter age of student " + (i+1) + ": ");
            ages[i] = sc.nextInt();
        }
        String[][] votingTable = checkVoting(ages);
        displayTable(votingTable);
        sc.close();
    }
}
