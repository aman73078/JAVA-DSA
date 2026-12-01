// https://www.hackerrank.com/challenges/electronics-shop/problem?isFullScreen=true

import java.util.Scanner;

public class Problem26 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int b = scanner.nextInt();
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[] keyboards = new int[n];
        int[] mouses = new int[m];
        int mostExpensive = 0;
        for(int i=0; i<n; i++){
            keyboards[i] = scanner.nextInt();
        }

        for(int j=0; j<m; j++){
            mouses[j] = scanner.nextInt();
        }

        for(Integer key: keyboards){
            for(Integer mou: mouses){
                int total = key + mou;
                if(total > b){
                    continue;
                }
                if(total > mostExpensive){
                    mostExpensive = total;
                }
            }
        }
        System.out.println(mostExpensive != 0 ? mostExpensive : -1);
    }
}
