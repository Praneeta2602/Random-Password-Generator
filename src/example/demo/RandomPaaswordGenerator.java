package example.demo;

import java.security.SecureRandom;
import java.util.*;

public class RandomPaaswordGenerator {

    private static String generaterandompassword(int numcapital, int specialcharacter, int numericvalue) {

        SecureRandom random = new SecureRandom();

        String capitalletters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String speccharacter = "@#$%^&*!?";
        String numvalues = "123456789";

        StringBuilder passwordbuilder = new StringBuilder();

        // Capital letters
        for (int i = 0; i < numcapital; i++) {
            char randomChar = capitalletters.charAt(random.nextInt(capitalletters.length()));
            passwordbuilder.append(randomChar);
        }

        // Special characters
        for (int i = 0; i < specialcharacter; i++) {
            char randomChar = speccharacter.charAt(random.nextInt(speccharacter.length()));
            passwordbuilder.append(randomChar);
        }

        // Numeric values
        for (int i = 0; i < numericvalue; i++) {
            char randomChar = numvalues.charAt(random.nextInt(numvalues.length()));
            passwordbuilder.append(randomChar);
        }

        // Shuffle password
        char[] passwordChars = passwordbuilder.toString().toCharArray();

        for (int i = passwordChars.length - 1; i > 0; i--) {
            int index = random.nextInt(i + 1);

            char temp = passwordChars[index];
            passwordChars[index] = passwordChars[i];
            passwordChars[i] = temp;
        }

        return new String(passwordChars);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of capital letters:");
        int numcapital = sc.nextInt();

        System.out.println("Enter number of special characters:");
        int specialcharacter = sc.nextInt();

        System.out.println("Enter number of numeric values:");
        int numericvalues = sc.nextInt();

        String password = generaterandompassword(numcapital, specialcharacter, numericvalues);

        System.out.println("Generated password: " + password);

        sc.close();
    }
}