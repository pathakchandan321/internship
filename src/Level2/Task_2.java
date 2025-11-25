package Level2;

import java.util.Scanner;

public class Task_2 {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("=== Password Strength Checker ===");

                System.out.print("Enter your password: ");
                String password = sc.nextLine();

                int strength = check(password);

                if (strength <= 2) {
                    System.out.println("Password Strength: WEAK");
                } else if (strength == 3 || strength == 4) {
                    System.out.println("Password Strength: MEDIUM");
                } else {
                    System.out.println("Password Strength: STRONG");
                }


            }

            public static int check(String pass) {
                int score = 0;

                if (pass.length() >= 8) {
                    score++;
                }

                if (pass.matches(".*[a-z].*")) {
                    score++;
                }

                if (pass.matches(".*[A-Z].*")) {
                    score++;
                }

                if (pass.matches(".*[0-9].*")) {
                    score++;
                }

                if (pass.matches(".*[@#$%^&+=!.,;:?*/()-].*")) {
                    score++;
                }

                return score;
            }
        }


/*
OUTPUT:
=== Password Strength Checker ===
Enter your password: Chandan$1234
Password Strength: STRONG

 */
