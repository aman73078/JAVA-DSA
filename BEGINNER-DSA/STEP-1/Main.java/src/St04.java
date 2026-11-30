// https://takeuforward.org/practice/dsa/palindrome-number
// https://www.naukri.com/code360/problems/palindrome-number_624662?leftPanelTabValue=SUBMISSION

import java.util.Scanner;

public class St04 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        System.out.println(isPalindrome(num));
    }

    static boolean isPalindrome(int num){
        int copyNum = num;
        int reverse = 0;
        while(copyNum > 0){
            reverse = reverse*10 + copyNum%10;
            copyNum /=10;
        }
        return reverse==num;
    }
}
