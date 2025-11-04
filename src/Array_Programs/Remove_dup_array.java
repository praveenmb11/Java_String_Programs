package Array_Programs;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Remove_dup_array {
    public static void main(String[] args) {
        int[] arr={1,3,4,5,4,3,2,2};

        System.out.println(Arrays.toString(arr));
        Set<Integer> set=new LinkedHashSet<>();
        for (int i=0;i< arr.length;i++){
            set.add(arr[i]);
        }
        System.out.println(set+ " ");
    }
}
