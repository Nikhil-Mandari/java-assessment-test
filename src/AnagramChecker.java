import java.util.Scanner;

public class AnagramChecker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Word1: ");
        String s1 = sc.nextLine();

        System.out.print("Word2: ");
        String s2 = sc.nextLine();

        // Convert to lowercase
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        // Remove spaces
        s1 = s1.replace(" ", "");
        s2 = s2.replace(" ", "");

        // Frequency array
        int[] arr = new int[26];

        // Count letters of first word
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            arr[ch - 'a']++;
        }

        // Subtract letters of second word
        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            arr[ch - 'a']--;
        }

        boolean anagram = true;

        // Check array values
        for (int i = 0; i < 26; i++) {
            if (arr[i] != 0) {
                anagram = false;
                break;
            }
        }

        // Output
        if (anagram) {
            System.out.println("Words are Anagrams");
        } else {
            System.out.println("Words are Not Anagrams");
        }

        sc.close();
    }
}