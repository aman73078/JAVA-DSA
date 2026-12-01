// https://www.hackerrank.com/challenges/angry-professor/problem?isFullScreen=true

import java.util.ArrayList;
import java.util.Scanner;

public class Problem28 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int testCases = scanner.nextInt();
        ArrayList<Integer> nList = new ArrayList<>();
        ArrayList<Integer> kList = new ArrayList<>();
        ArrayList<ArrayList<Integer>> nStudentList = new ArrayList<>();
        for(int i=0; i<testCases; i++){
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            nList.add(n);
            kList.add(k);
            ArrayList<Integer> arr = new ArrayList<>();
            for(int j=0; j<n; j++){
                arr.add(scanner.nextInt());
            }
            nStudentList.add(arr);
        }

        for(int t=0; t<testCases; t++){
            int n = nList.get(t);
            int k = kList.get(t);
            ArrayList<Integer> studentList = nStudentList.get(t);
            int count = 0;
            for(int i=0; i<studentList.size(); i++){
                if(studentList.get(i) <= 0){
                    count++;
                }
            }
            System.out.println(count >= k ? "NO" : "YES");
        }
    }
}
