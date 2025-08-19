public class StringArrays {
    public static String findLongestName(String[] names) {
        String longest = names[0];
        for (String name : names) {
            if (name.length() > longest.length()) {
                longest = name;
            }
        }
        return longest;
    }
    public static int countNamesStartingWith(String[] names, char letter) {
        int count = 0;
        char lowerLetter = Character.toLowerCase(letter);
        for (String name : names) {
            if (!name.isEmpty() && Character.toLowerCase(name.charAt(0)) == lowerLetter) {
                count++;
            }
        }
        return count;
    }
    public static String[] formatNames(String[] names) {
        String[] formatted = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            String[] parts = names[i].split(" ");
            if (parts.length == 2) {
                formatted[i] = parts[1] + ", " + parts[0];
            } else {
                formatted[i] = names[i];
            }
        }
        return formatted;
    }
    public static void main(String[] args) {
        String[] students = {
            "Soham B", 
            "Muhammed ali", 
            "Sayeed khan",
            "mike tyson", 
            "William Shakespeare",
        };
        System.out.println("Longest name: " + findLongestName(students));
        char letter = 'A';
        System.out.println("Number of names starting with '" + letter + "': " +
                           countNamesStartingWith(students, letter));
        System.out.println("\nFormatted names:");
        String[] formatted = formatNames(students);
        for (String name : formatted) {
            System.out.println(name);
        }
    }
}
