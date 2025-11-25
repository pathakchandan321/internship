package Level1;

import java.util.Scanner;

class AvgCalculator{
    public static double avg(int n){
        Scanner in=new Scanner(System.in);
        double d=n;
        int count=0;
        double sum=0;
        while (n != 0){
            count++;
            System.out.print("enter the marks of subject "+count+":");
            double marks=in.nextDouble();
            sum=sum+marks;
            n--;
        }
        return sum/d;
    }
}
public class Task_3 {
    public static void main(String[] args) {
        System.out.println("enter the number of grades to be entered");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print("Average marks = "+AvgCalculator.avg(n));
    }
}

/*
output:
      enter the number of grades to be entered
      3
      enter the marks of subject 1:83
      enter the marks of subject 2:54
      enter the marks of subject 3:79
      Average marks = 72.0

 */