package Array_Programs;

import java.util.LinkedHashMap;
import java.util.Map;

public class Frequency {
    public static void main(String[] args) {
        int[] arr={1,3,2,1,2,3,2,2,1,2,3,2,3,2,3,1,2,2,2,2,1};
        Map<Integer,Integer> map=new LinkedHashMap<>();
        for (int i=0;i< arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        map.forEach((k,v)->{
            System.out.println(k+" -> "+v);
        });
    }
}
