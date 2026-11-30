// https://takeuforward.org/practice/dsa/return-the-largest-digit-in-a-number

import java.util.Scanner;

public class St05 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        System.out.println(largestDigit(num));
    }

    static int largestDigit(int num){
        int largest = 0;
        while(num>0){
            int lastDigit = num%10;
            num /=10;
            if(lastDigit > largest){
                largest = lastDigit;
            }
        }
        return largest;
    }
}
