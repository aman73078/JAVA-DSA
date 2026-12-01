// https://www.hackerrank.com/challenges/utopian-tree/problem?isFullScreen=true

import java.util.Scanner;

public class Problem27 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = scanner.nextInt();
        }

        for(Integer ele: arr){
            int height = 1;
            for(int i=1; i<=ele; i++){
                height = i%2!=0 ? height*2 : height+1;
            }
            System.out.println(height);
        }
    }
}
