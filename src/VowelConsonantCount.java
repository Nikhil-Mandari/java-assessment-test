import java.util.Scanner;

public class VowelConsonantCount {
           public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a string: ");
            String str = sc.nextLine();

            int vowels = 0;
            int consonants = 0;

            // Convert string to lowercase to find the vowels simply
            str = str.toLowerCase();

            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);

                // Check if character is alphabet
                if (ch >= 'a' && ch <= 'z') {

                    if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                        vowels++;
                    } else {
                        consonants++;
                    }
                }
            }

            System.out.println("Number of vowels: " + vowels);
            System.out.println("Number of consonants: " + consonants);

            sc.close();
        }
    }

