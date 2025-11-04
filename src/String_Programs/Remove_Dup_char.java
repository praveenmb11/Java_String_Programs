package String_Programs;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Remove_Dup_char {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a string to remove duplicate from string");
        String s= sc.nextLine();
        System.out.println(s);
        Set<Character> set=new LinkedHashSet<>();
        for(int i=0;i<s.length();i++){
            set.add(s.charAt(i));
        }
        System.out.println(set);
    }
}
