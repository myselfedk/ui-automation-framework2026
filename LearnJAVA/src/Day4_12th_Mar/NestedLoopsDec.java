package Day4_12th_Mar;


public class NestedLoopsDec {
    public static void main (String[] args){
        int i = 3;

        while(i >= 1){
            int j = 1;

            while(j <= i){
                System.out.print("*");
                j++;
            }

            System.out.println();
            i--;
        }}
}