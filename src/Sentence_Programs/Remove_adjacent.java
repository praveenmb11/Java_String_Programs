package Sentence_Programs;

import java.util.Scanner;

public class Remove_adjacent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence to reverse");
        String s1=sc.nextLine();
        System.out.println(s1);
        String[] s2=s1.split(" ");
        for(int i=0;i<s2.length-1;i++){
           if(!s2[i].equals(s2[i+1]))
            {
                System.out.print(s2[i]+" ");
            }
        }
        System.out.print(s2[s2.length-1]);
    }
}
