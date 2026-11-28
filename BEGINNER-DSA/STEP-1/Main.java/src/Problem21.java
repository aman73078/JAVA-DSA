// https://www.hackerrank.com/challenges/cats-and-a-mouse/problem?isFullScreen=true

import java.util.ArrayList;
import java.util.Scanner;

public class Problem21 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        ArrayList<ArrayList<Integer>> container = new ArrayList<>();
        for(int i=0; i<n; i++){
            ArrayList<Integer> arr = new ArrayList<>();
            for(int j=0; j<3; j++){
                arr.add(scanner.nextInt());
            }
            container.add(arr);
        }
        for(int i=0; i<container.size(); i++){
            int x = container.get(i).get(0);
            int y = container.get(i).get(1);
            int z = container.get(i).get(2);
            int distA = Math.abs(x-z);
            int distB = Math.abs(y-z);
            String result = "";
            if(distB == distA){
                result = "Mouse C";
            } else if (distA<distB) {
                result = "Cat A";
            }else{
                result = "Cat B";
            }
            System.out.println(result);
        }
    }
}
