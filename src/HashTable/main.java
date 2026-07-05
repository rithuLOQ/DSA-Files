package HashTable;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

//https://share.gemini.google/W2lrtSCnDla2
//https://chatgpt.com/share/6a47bbcf-4ad8-83e9-af64-c6671ff14e21

public class main {
    public static void main(String[] args) {
        HashMap<Integer,String> map=new HashMap<>();
        map.put(28,"Rithul");
        map.put(7, "Samiksha");
        map.put(1,"Durga Devi");
        map.put(10,"Vinoth");
        Set<Integer> set=map.keySet();
        System.out.println(set);
        System.out.println(map.size());
        System.out.println();

        //entrySet() gives the whole dataset
        for(Map.Entry<Integer,String> entry : map.entrySet()){
            System.out.print(entry.getKey() + " ");
            System.out.println(entry.getValue());
        }
        System.out.println();
        System.out.println(map.entrySet());
        System.out.println();

        //Copies the 'map' to 'map2'
        HashMap<Integer, String> map2=new HashMap<>();
        map2.putAll(map);


        map.forEach((k,v)-> System.out.println("Key: " + k + ", Value: " + v));
        System.out.println();

        HashMap<Integer,String> map3=(HashMap<Integer, String>) map.clone();
        System.out.println(map3.get(10));
        map.put(10,"Kanna");
        System.out.println(map.get(10));
        System.out.println(map3.get(10));
        System.out.println();


        map.compute(1,(k,v)->v+" Fruit");
        System.out.println(map.get(1));
        map.replace(10,"Vinoth");
        System.out.println(map.get(10));


        
    }
}
