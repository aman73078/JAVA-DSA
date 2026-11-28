// https://www.hackerrank.com/challenges/day-of-the-programmer/problem?isFullScreen=true

import java.util.Scanner;

public class Problem22 {

    public static String dayOfProgrammer(int year) {
        if (year == 1918) {
            return "26.09.1918";
        }

        boolean isLeap;
        if (year < 1918) {
            isLeap = (year % 4 == 0);
        } else {
            isLeap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
        }

        String day = isLeap ? "12" : "13";
        return day + ".09." + year;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int year = scanner.nextInt();
        System.out.println(dayOfProgrammer(year));
        scanner.close();
    }
}