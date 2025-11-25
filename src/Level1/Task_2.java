package Level1;

import java.util.Scanner;

class Check{
    public static boolean palindromeChacker(String s){
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int f=0,l=s.length()-1;
        while (f<l){
            if (s.charAt(f) != s.charAt(l)){
                return false;
            }
            f++;
            l--;
        }
        return true;
    }
}
public class Task_2 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter a word or sentence");
        String str=s.nextLine();
        if (Check.palindromeChacker(str)){
            System.out.println("the given word or sentence is a palindrome");
        }else{
            System.out.println("it is not palindrome");
        }

    }
}

/*
OUTPUT:
        enter a word or sentence
        madam
        the given word or sentence is a palindrome
 */