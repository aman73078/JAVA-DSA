// https://www.hackerrank.com/challenges/the-hurdle-race/problem?isFullScreen=true

import java.util.ArrayList;
import java.util.Scanner;

public class Problem24 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0; i<n; i++){
            arr.add(scanner.nextInt());

        }

        int result = noOfDoses(arr,k);
        System.out.println(result);
    }

    static int noOfDoses(ArrayList<Integer> arr, int k){
        int max = 0;
        for(Integer height : arr){
            max = Math.max(max, height);
        }

        return k > max ? 0 : max-k;
    }
}
