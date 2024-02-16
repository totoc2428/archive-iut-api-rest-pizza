package dao.SQL.input;

import java.util.Scanner;

public class UserInput {
    public static String readUserInput(String show) {
        System.out.println(show);
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        sc.close();
        return str;
    }
}
