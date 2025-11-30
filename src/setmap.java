/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;


public class setmap {
     public static void main(String[] args) {
         System.out.println("===== SET DEMONSTRATION =====");

        
        HashSet<String> fruits = new HashSet<>();
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Apple"); 

        System.out.println("fruits: " + fruits);
        System.out.println("Contains 'Mango'? " + fruits.contains("Mango"));
        fruits.remove("Banana");
        System.out.println("After removing Banana: " + fruits);


        
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Red");
        linkedHashSet.add("Green");
        linkedHashSet.add("Blue");

        System.out.println("\nLinkedHashSet (Ordered): " + linkedHashSet);
        
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(40);
        treeSet.add(10);
        treeSet.add( 30);
        treeSet.add( 20);

        System.out.println("\nTreeSet (Sorted): " + treeSet);
        System.out.println("First element: " + ((TreeSet<Integer>) treeSet).first());
        System.out.println("Last element: " + ((TreeSet<Integer>) treeSet).last());
        
        System.out.println("\n===== MAP DEMONSTRATION =====");

        
        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(101, "Alice");
        hashMap.put(102, "Bob");
        hashMap.put(103, "Charlie");

        System.out.println("HashMap: " + hashMap);
        System.out.println("Get key 102: " + hashMap.get(102));
        System.out.println("Contains key 101? " + hashMap.containsKey(101));
        hashMap.remove(103);
        System.out.println("After removing key 103: " + hashMap);


        
        Map<String, Integer> linkedHashMap2 = new LinkedHashMap<>();
        linkedHashMap2.put("Nepal", 1);
        linkedHashMap2.put("India", 2);
        linkedHashMap2.put("China", 3);

        System.out.println("\nLinkedHashMap (Ordered): " + linkedHashMap2);


        
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Zebra", 5);
        treeMap.put("Apple", 1);
        treeMap.put("Monkey", 3);

        System.out.println("\nTreeMap (Sorted by Keys): " + treeMap);
        System.out.println("First Key: " + ((TreeMap<String, Integer>) treeMap).firstKey());
        System.out.println("Last Key: " + ((TreeMap<String, Integer>) treeMap).lastKey());


        
        System.out.println("\nIterating TreeMap:");
        for (Map.Entry<String, Integer> entry : treeMap.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
        
     }
    
}
