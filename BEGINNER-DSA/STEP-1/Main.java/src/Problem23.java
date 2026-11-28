// https://www.hackerrank.com/challenges/counting-valleys/problem?isFullScreen=true

import java.util.Scanner;

public class Problem23 {
   public static void main(String[] args){
       Scanner scanner = new Scanner(System.in);
       int n = scanner.nextInt();
       String path = scanner.next();
       path = path.substring(0, Math.min(path.length(), n));
       int level = 0;
       int valleyCount = 0;
       for(int i=0; i<n; i++){
           if (path.charAt(i) == 'U'){
               level++;
           } else if (path.charAt(i) == 'D') {
               if(level == 0){
                   valleyCount++;
               }
               level--;
           }
       }
       System.out.println(valleyCount);
   }
}
