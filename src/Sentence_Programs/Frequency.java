package Sentence_Programs;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class Frequency {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a Strig to find the number of times an word is repeated");
        String s1 = sc.nextLine();
        String[] s2=s1.split(" ");
        HashMap<String,Integer> hashMap=new LinkedHashMap<>();

        for(int i=0;i<s2.length;i++){
            hashMap.put(s2[i], hashMap.getOrDefault(s2[i],0)+1);

        }

        hashMap.forEach((k,v)->{
            System.out.println(k+"->"+v);
        });
    }
}
