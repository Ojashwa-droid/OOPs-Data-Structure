package com.ojash.algo.stringmatching;

import java.util.*;

public class KMPAlgorithm {
    public static void main(String[] args) {
        String text = "aaacAJLJAJDBAWDBLAWWDaaaa";
        String pattern = "aaa";
//        System.out.println(kmpSearch(text, pattern));
        StringBuilder stringBuilder = new StringBuilder(text);
        stringBuilder.insert(0, 'c');
        System.out.println(stringBuilder.toString());
//        Stack<Character> stack = new Stack<>();
//        stack.peek();
//        stack.pop();

        System.out.println(Character.isLetterOrDigit('1'));
        String lowerCase = stringBuilder.toString().toLowerCase();
        System.out.println(lowerCase);

        char a = 'a';
        char b = (char) (a + 1);
        System.out.println(b);



        Map<Integer, List<Integer>> hashMap = new HashMap<>();
        for (List<Integer> value : hashMap.values()) {

        }

    }

    private static List<Integer> kmpSearch(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        if (m > n) {
            return new ArrayList<>();
        }

        int[] LPS = calculateLPSArray(pattern);
        List<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;
        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }
            if (j == m) {
                // We found a match
                result.add(i - j);
                j = LPS[j - 1];
            }
            else if (text.charAt(i) != pattern.charAt(j)) {
                if (j == 0) {
                    i++;
                } else {
                    j = LPS[j - 1];
                }
            }
        }
        return result;
    }

    private static int[] calculateLPSArray(String pattern) {
        int i = 1;
        int length = 0;

        int[] LPS = new int[pattern.length()];
        LPS[0] = 0;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(length)) {
                length++;
                LPS[i] = length;
                i++;
            } else {
                if (length != 0)
                    length = LPS[length - 1];
                else
                    i++;
            }
        }
        return LPS;
    }
}
