package Level2;

import java.io.*;
import java.util.Scanner;

public class Task_3 {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                System.out.println("=== File Encryption / Decryption ===");
                System.out.print("Enter file path: ");
                String filePath = sc.nextLine();

                System.out.print("Choose (1) Encrypt or (2) Decrypt: ");
                int choice = sc.nextInt();

                if (choice == 1) {
                    encryptFile(filePath);
                } else if (choice == 2) {
                    decryptFile(filePath);
                } else {
                    System.out.println("Invalid choice!");
                }

                sc.close();
            }


            public static void encryptFile(String filePath) {
                processFile(filePath, filePath + "_encrypted.txt", 3);
                System.out.println("File encrypted successfully: " + filePath + "_encrypted.txt");
            }


            public static void decryptFile(String filePath) {
                processFile(filePath, filePath + "_decrypted.txt", -3);
                System.out.println("File decrypted successfully: " + filePath + "_decrypted.txt");
            }


            public static void processFile(String inputPath, String outputPath, int shift) {
                try {
                        BufferedReader br = new BufferedReader(new FileReader(inputPath));
                        BufferedWriter bw = new BufferedWriter(new FileWriter(outputPath));

                    int ch;
                    while ((ch = br.read()) != -1) {
                        bw.write(ch + shift);
                    }

                } catch (IOException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
}

/*
OUTPUT:
=== File Encryption / Decryption ===
Enter file path: info.txt
Choose (1) Encrypt or (2) Decrypt: 1
Error: info.txt (The system cannot find the file specified)
File encrypted successfully: info.txt_encrypted.txt

 */
