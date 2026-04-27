package com.ojash.algo.stringmatching;

public class RabinKarpAlgorithmDemo {
    public static void main(String[] args) {
        String text = "lazy dog";
        String pattern = "g";
        System.out.println(rabinKarp(text, pattern));
    }

    public static int rabinKarp(String text, String pattern) {
        int patternLength = pattern.length();
        int textLength = text.length();

        if (patternLength > textLength) {
            return -1;
        }

        long prime = 1_000_000_007;
        int base = 256;
        long patternHashCode = calculateHash(pattern, base, prime);
        long hashCode = calculateHash(text.substring(0, patternLength), base, prime);

        long power = 1;
        for (int i = 0; i < patternLength - 1; i++) {
            power = (power * 256) % prime;
        }

        int i = 0;
        while (i <= textLength - patternLength) {
            if (hashCode == patternHashCode) {
                if (text.regionMatches(i, pattern, 0, patternLength)) return i;
            }

            if (i < textLength - patternLength) {
                char leftMostChar = text.charAt(i);
                char rightMostChar = text.charAt(i + patternLength);
                hashCode = updateHash(hashCode, leftMostChar, rightMostChar, power, base, prime);
            }
            i++;
        }
        return -1;
    }

    public static long calculateHash(String s, int base, long prime) {
        long hash = 0;
        for (int i = 0; i < s.length(); i++) {
            hash = (hash * base + s.charAt(i)) % prime;
        }
        return hash;
    }

    private static long updateHash(long hashCode, char leftMostChar, char rightMostChar,
                                   long power, int base, long prime) {
        hashCode = (((hashCode - leftMostChar * power) * base) + rightMostChar) % prime;
        if (hashCode < 0) hashCode += prime;
        return hashCode;
    }

//    public static int matches(String text, String pattern, int start, int patternLength) {
//        if (pattern.length() > text.length()) return -1;
//
//        int patternIndex = 0;
//        int textIndex = start;
//
//        while ((patternIndex < patternLength) && (text.charAt(textIndex) == pattern.charAt(patternIndex))) {
//            textIndex++;
//            patternIndex++;
//        }
//
//        if (patternIndex == patternLength) {
//            return start;
//        }
//        return -1;
//    }
}
