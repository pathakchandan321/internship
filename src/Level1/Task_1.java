package Level1;

import java.util.Scanner;

class TempConverter{
    public static void converter(double temp,char unit){
        unit=Character.toUpperCase(unit);
        if (unit=='C'){
            double t=(9*temp)/5;
            double f=t+32;
            System.out.println(temp+"C"+" = "+f+"F");
        }else {
            double x=(temp-32)/9;
            double c=x*5;
            System.out.println(temp+"F"+" = "+c+"C");
        }

    }
}
public class Task_1 {
    public static void main(String[] args) {
        System.out.println("enter a temperature value: ");
        Scanner in=new Scanner(System.in);
        double temp=in.nextDouble();
        System.out.println("enter the unit of measurement");
        char unit=in.next().charAt(0);
        TempConverter.converter(temp,unit);
    }
}
/*
OUTPUT:
        enter a temperature value:
        50
        enter the unit of measurement
        c
        50.0C = 122.0F
*/