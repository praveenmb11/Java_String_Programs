package Sentence_Programs;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Remove_Dup_sentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence to remove duplicate from it: ");
        String s1= sc.nextLine();
        System.out.println(s1);
        String[] s2=s1.split(" ");
        Set<String> set=new LinkedHashSet<>();
        for (int i=0;i<s2.length;i++){
            set.add(s2[i]);
        }
        System.out.println(set+ " ");


    }
}
