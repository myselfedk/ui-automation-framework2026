package Day1_3rd_March;

import java.util.Scanner;

public class EvenOddInputCombination {
    public static void main (String [] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a Number ;");
                int num1 = sc. nextInt();

                System.out.println("Enter another Number");
                int num2 = sc.nextInt();
                int num = num1+num2;
        if (num % 2 == 0) {
            System.out.println("This is EVEN");
        } else {
            System.out.println("This is ODD");
        }


    }
}
