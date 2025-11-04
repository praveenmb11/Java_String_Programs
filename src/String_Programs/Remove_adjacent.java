package String_Programs;

import java.util.Scanner;

public class Remove_adjacent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String to remove adjacent letters");
        String s1=sc.nextLine();
        System.out.println(s1);
        char[] c1=s1.toCharArray();
        for(int i=0;i< c1.length-1;i++){
            if(c1[i]!=c1[i+1]){
                System.out.print(c1[i]);
            }
        }
        System.out.print(c1[c1.length-1]);

    }
}
