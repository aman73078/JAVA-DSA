// https://takeuforward.org/practice/dsa/count-all-digits-of-a-number
// https://www.naukri.com/code360/problems/number-of-digits_9173?leftPanelTabValue=SUBMISSION
import java.util.Scanner;

public class St01 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();

        System.out.println(countDigit(num));
//        ***************** or *****************
        int digit = (int) Math.log10(num) + 1;
        System.out.println(Math.abs(digit));

    }

    static int countDigit(int num){
        if(num==0) return 0;
        int count = 0;
        while (num > 0){
            num = num/10;
            count++;
        }
        return count;
    }
}
