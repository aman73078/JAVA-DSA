// https://www.hackerrank.com/challenges/between-two-sets/problem?isFullScreen=true
import java.util.Scanner;
import java.util.ArrayList;

public class Problem20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1 = scanner.nextInt();
        int n2 = scanner.nextInt();

        ArrayList<Integer> arr1 = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();
        for (int i = 0; i < n1; i++) {
            arr1.add(scanner.nextInt());
        }
        for (int i = 0; i < n2; i++) {
            arr2.add(scanner.nextInt());
        }


        int count = result(arr1,arr2);
        System.out.println(count);
    }

    static int result(ArrayList<Integer> arr1, ArrayList<Integer> arr2){
        int count = 0;
        int lcmA = arr1.get(0);
        for(int i=1; i<arr1.size(); i++){
            lcmA = lcm(lcmA, arr1.get(i));
        }
        int gcdB = arr2.get(0);
        for(int i=1; i<arr2.size(); i++){
            gcdB = gcd(gcdB, arr2.get(i));
        }

        if(lcmA == 0 || gcdB%lcmA != 0){
            return 0;
        }

        for(int multiple = lcmA; multiple<=gcdB; multiple+=lcmA){
            if(gcdB%multiple==0){
                count++;
            }
        }
        return count;
    }

    static int lcm(int a, int b){
        if(a == 0 || b == 0) return 0;
        return Math.abs((a/gcd(a,b))*b);
    }

    static int gcd(int a, int b){
        while(a>0 && b>0){
            if(a>b){
                a = a%b;
            }else{
                b = b%a;
            }
        }
        return a==0 ? b : a;
    }
}
