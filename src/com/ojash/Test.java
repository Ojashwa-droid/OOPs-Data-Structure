package com.ojash;


import java.util.*;

public class Test {
    public static void main(String[] args) {
        Map<Character, Integer> s1Freq = new HashMap<>();
        Map<Character, Integer> s2Freq = new HashMap<>();
        System.out.println( s1Freq.equals(s2Freq));
//        Queue<Integer> priorityQueue = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
//        priorityQueue.remove();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.reverse();

    }
}

//        int[] arr = new int[10];
//
//
//        ArrayList<Integer> list = new ArrayList<>();
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        list.add(38);
//
//        int size = list.size();
//        for (int i = 0; i < size; i++){
//            arr[i] = list.get(i);
//        }
//
//        System.out.println(Arrays.toString(arr));
//
//        Stack<Character> stack = new Stack<>();
//
//        for (int i = 0; i < s.length(); i++) {
//            char ch = s.charAt(i);
//
//            if (!stack.isEmpty() && stack.peek() == '(' && ch == ')') {
//                stack.pop();
//            } else {
//                stack.push(ch);
//            }
//        }
/// /        return stack.size();
//
//    }
//    static void secondLargestNum(int[] arr) {
//        int largest = Integer.MIN_VALUE;
//        int secondLargest = Integer.MIN_VALUE;
//        for (int i = 0; i < arr.length - 1; i++) {
//            if (arr[i] > largest) {
//                secondLargest = largest;
//                largest = arr[i];
//            } else if (arr[i] > secondLargest && arr[i] != largest) {
//                secondLargest = arr[i];
//            }
//        }
//        System.out.println("largest number in array is : " + largest);
//
//        if (secondLargest != Integer.MIN_VALUE) {
//            System.out.println("second largest element in array is : " + secondLargest);
//        } else {
//            System.out.println("no second largest value exists");
//        }
//    }
//}


//    public static void main(String[] args) {
//        String s = "Hello          W.o.r.ld";
//        char charAt = s.charAt(s.length() - 1);
////        System.out.println(charAt);
//
//        StringBuilder stringBuilder = new StringBuilder(s);
//        stringBuilder.delete(0, s.length());
////        System.out.println(stringBuilder.toString());
////        System.out.println(stringBuilder.length());
//        stringBuilder.trimToSize();
//        Math.pow(1, 2);
//
//
//        String[] split = s.split(" +");
//        System.out.println(Arrays.toString(split));
//
//        Map<Character, Character> hashMap = new HashMap<>();
//        for (Character c : hashMap.keySet()) {
//
//        }
//
//        boolean helllo = s.contains("ello");
//        System.out.println(helllo);
//        String replaced = s.replace(".", "");
//        System.out.println(replaced);
//
////        Map<Character, Integer> hashMap = new HashMap<>();
//
////        for (int i = 0; i < s.length(); i++) {
////            char ch = s.charAt(i);
////            hashMap.put(ch, hashMap.getOrDefault(ch, 0) + 1);
////        }
////
////        // Using Priority Queue (max heap)
////        Queue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>(
////                (a, b) -> (b.getValue() - a.getValue())
////        );
//
////        pq.addAll(hashMap.entrySet());
////        Map.Entry<Character, Integer> topEntry = pq.poll();
////        int ch = topEntry.getKey();
////        int count = topEntry.getValue();
////
////        List<Integer> list = new ArrayList<>();
////        list.add(1);
////        list.add(2);
////        list.add(3);
////        list.replaceAll(x -> x * 2);
////        System.out.println(list);
////
////
////        String num = "-129";
////        Integer integer = Integer.valueOf(num);
////        System.out.println(integer);
////        Set<Character> set = new HashSet<>();
////        Character.isAlphabetic(s.charAt(0));
//    }
