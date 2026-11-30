// https://www.naukri.com/code360/problems/reverse-of-a-number_624652?leftPanelTabValue=SUBMISSION
// https://takeuforward.org/practice/dsa/reverse-a-number

import java.util.Scanner;

public class St03 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        System.out.println(numReverse(num));
    }

    static int numReverse(int num){
        int reverse = 0;
        while (num > 0) {
            reverse = reverse*10 + num%10;
            num = num/10;
        }
        return reverse;
    }
}
