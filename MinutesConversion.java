import java .util.Scanner;
public class MinutesConversion {
    public static void main (String[]args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of minutes  ");
        int min = input.nextInt();
        double hours =min/60;
        double days =min/1440;
        System.out.println("hours are "+hours);
        System.out.println("days are  "+ days);
    }
}