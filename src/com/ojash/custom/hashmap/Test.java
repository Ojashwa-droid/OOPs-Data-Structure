package com.ojash.custom.hashmap;

public class Test {
    public static void main(String[] args) {
//        CustomHashMap hashMap = new CustomHashMap();
//        hashMap.put("key1", "value1");
//        hashMap.put("key2", "value2");
//
//        String result = hashMap.get("key1");
//        System.out.println(result);
//
//        String s = hashMap.getOrDefault("Ojashwa", "Bramhin");
//        System.out.println(s);

        HashMapFinal<String, String> map = new HashMapFinal<>();
        map.put("key1", "value1");
        map.put("key2", "value2");
        map.put("key2", "value23");
        System.out.println(map);
    }
}
