// https://www.hackerrank.com/challenges/designer-pdf-viewer/problem?isFullScreen=true

import java.util.ArrayList;
import java.util.Scanner;

public class Problem25 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> heights = new ArrayList<>();
        for(int i=0; i<26; i++){
            heights.add(scanner.nextInt());
        }
        String word = scanner.next();
        int maxHeight = 0;
        int width = word.length();
        for(int i=0; i<word.length(); i++){
            int index = word.charAt(i) - 'a';
            if(heights.get(index) > maxHeight){
                maxHeight = heights.get(index);
            }
        }

        int area = maxHeight * width;
        System.out.println(area);
    }
}
