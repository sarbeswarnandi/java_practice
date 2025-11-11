import java.util.*;

public class hashing{
    public static void main(String args[]){
        HashMap<String, Integer> map = new HashMap<>();

        //intertion
        map.put("India",120);
        map.put("US",30);
        map.put("China",150);

        System.out.println(map);

        map.put("UK",160);
        System.out.println(map);

        //search
        // if(map.containsKey("Indo")){
        //     System.out.println("key is present in the map");

        // }else{
        //     System.out.println("key is not present in the map");
        // }

        // System.out.println(map.get("China"));  //key exist
        // System.out.println(map.get("Indo")); // key doesnt

        // int arr[] = {12, 15, 18,20};
        // for(int i = 0; i<4; i++){
        //     System.out.println(arr[i]+" ");
        // }
        // System.out.println();

        // for (int val : arr ){
        //     System.out.println(val + " ");
        // }
        // System.out.println();
        // for (int val : arr)
        // for (Map.Entry<String, Integer> e : map.entrySet()){
        //     System.out.println(e.getKey() +" " +  e.getValue());
        //     // System.out.println(e.getValue());
        // }

        // //keyset
        // Set<String> keys = map.keySet();
        // for (String key : keys) {
        //     System.out.println(key+ ' ' + map.get(key));
        // }

        //remove

        map.remove("UK");
        System.out.println(map);


    }
}