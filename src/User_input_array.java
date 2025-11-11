import com.sun.source.tree.BreakTree;

import java.security.PublicKey;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class User_input_array {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of an array");
        int size = sc.nextInt();
        String s[] = new String[size];
        for (int i = 0; i < s.length; i++) {
            System.out.println("enter the elements for index "+i);
            s[i] = sc.next();
        }
        Arrays.sort(s);
        for (String e : s) {
            System.out.println(e);
        }
    }}






