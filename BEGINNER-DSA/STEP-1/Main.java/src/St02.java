// https://takeuforward.org/practice/dsa/count-number-of-odd-digits-in-a-number

import java.util.Scanner;

public class St02 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        System.out.println(countOddDigits(num));
    }

    static int countOddDigits(int num){
        int count = 0;
        while(num!=0){
            int lastDigit = num%10;
            num = num/10;
            if(lastDigit%2!=0){
                count++;
            }
        }
        return count;
    }
}
