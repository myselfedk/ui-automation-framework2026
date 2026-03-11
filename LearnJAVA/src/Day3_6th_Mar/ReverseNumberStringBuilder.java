package Day3_6th_Mar;
public class ReverseNumberStringBuilder {
    public static void main (String [] args){
        int number = 123445;
        String reverseStr = new StringBuilder(String.valueOf(number)).reverse().toString();
        int reverse = Integer.parseInt(reverseStr);
        System.out.println(reverse);
    }

}