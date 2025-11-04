package String_Programs;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Frequency {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string to find the frequency ");
        String s1=sc.nextLine();
        char[] c1=s1.toCharArray();
        Map<Character,Integer> map=new LinkedHashMap<>();
        for (int i=0;i< c1.length;i++){
            map.put(c1[i],map.getOrDefault(c1[i],0)+1);

        }
        map.forEach((k,v)->{
            System.out.println(k+"->"+v);
        });
    }
}
