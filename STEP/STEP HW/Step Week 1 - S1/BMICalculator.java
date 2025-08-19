import java.util.Scanner;
public class BMICalculator {
    public static String[] calculateBMI(double weight, double heightCm) {
        double heightM = heightCm / 100;
        double bmi = weight / (heightM * heightM);
        String status;

        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25) {
            status = "Normal";
        } else if (bmi < 30) {
            status = "Overweight";
        } else {
            status = "Obese";
        }
        return new String[] { String.format("%.2f", bmi), status };
    }
    public static String[][] processTeam(double[][] teamData) {
        String[][] result = new String[teamData.length][4];
        for (int i = 0; i < teamData.length; i++) {
            double weight = teamData[i][0];
            double height = teamData[i][1];
            String[] bmiInfo = calculateBMI(weight, height);
            result[i][0] = String.valueOf(height);   
            result[i][1] = String.valueOf(weight);   
            result[i][2] = bmiInfo[0];              
            result[i][3] = bmiInfo[1];               
        }
        return result;
    }
    public static void displayResults(String[][] data) {
        System.out.printf("%-10s %-10s %-10s %-15s\n", "Height(cm)", "Weight(kg)", "BMI", "Status");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-10s %-10s %-10s %-15s\n", data[i][0], data[i][1], data[i][2], data[i][3]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] teamData = new double[10][2];
        for (int i = 0; i < 10; i++) {
            System.out.println("Enter weight (kg) for person " + (i + 1) + ": ");
            teamData[i][0] = sc.nextDouble();
            System.out.println("Enter height (cm) for person " + (i + 1) + ": ");
            teamData[i][1] = sc.nextDouble();
        }
        String[][] results = processTeam(teamData);
        displayResults(results);
        sc.close();
    }
}
