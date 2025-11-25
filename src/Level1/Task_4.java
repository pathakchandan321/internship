package Level1;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task_4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password length: ");
        int length = sc.nextInt();
        sc.nextLine();

        System.out.print("Include UpperCase? (y/n): ");
        boolean includeUpperCase = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include LowerCase? (y/n): ");
        boolean includeLowerCase = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include Numbers? (y/n): ");
        boolean includeNumbers = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include Special Characters? (y/n): ");
        boolean includeSpecial = sc.nextLine().equalsIgnoreCase("y");

        String password = generatePassword(length, includeNumbers, includeLowerCase, includeUpperCase, includeSpecial);

        if (password == null) {
            System.out.println("Please select at least one character type!!");
        } else {
            System.out.println("Generated Password = " + password);
        }
    }


    public static String generatePassword(int length, boolean numbers, boolean lower, boolean upper, boolean special) {

        String num = "0123456789";
        String low = "abcdefghijklmnopqrstuvwxyz";
        String up = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String sp = "!@#$%^&*()-_=+<>?/{}";

        List<Character> passwordChars = new ArrayList<>();
        StringBuilder allowed = new StringBuilder();

        SecureRandom random = new SecureRandom();


        if (numbers) {
            allowed.append(num);
            passwordChars.add(num.charAt(random.nextInt(num.length())));
        }
        if (lower) {
            allowed.append(low);
            passwordChars.add(low.charAt(random.nextInt(low.length())));
        }
        if (upper) {
            allowed.append(up);
            passwordChars.add(up.charAt(random.nextInt(up.length())));
        }
        if (special) {
            allowed.append(sp);
            passwordChars.add(sp.charAt(random.nextInt(sp.length())));
        }

        if (allowed.length() == 0) return null;

        // Fill remaining length
        while (passwordChars.size() < length) {
            passwordChars.add(allowed.charAt(random.nextInt(allowed.length())));
        }

        java.util.Collections.shuffle(passwordChars);

        StringBuilder finalPassword = new StringBuilder();
        for (char c : passwordChars) finalPassword.append(c);

        return finalPassword.toString();
    }
}

/*
OUTPUT:
       Enter password length: 5
       Include UpperCase? (y/n): y
       Include LowerCase? (y/n): y
       Include Numbers? (y/n): y
       Include Special Characters? (y/n): y
       Generated Password = )v8CG
 */