package a2026;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class A4 {

    private static int bestPattern = Integer.MAX_VALUE;

    public static String tryPattern(String patternSoFar, String input) {
        if (patternSoFar.isEmpty()) return null;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) != '?' && patternSoFar.charAt(i % patternSoFar.length()) != input.charAt(i)) {
                return null;
            }
        }
        if (patternSoFar.length() < bestPattern) {
            bestPattern = patternSoFar.length();
        }
        return patternSoFar;
    }
    public static String findPattern(String input) {
        bestPattern = Integer.MAX_VALUE;
        return findPattern(input, new StringBuilder(), 0);
    }
    public static String findPattern(String input, StringBuilder patternSoFar, int currentIndex) {
        if (patternSoFar.length() > bestPattern) {
            return null;
        }
        if (tryPattern(patternSoFar.toString(), input) != null) {
            return patternSoFar.toString();
        }
        for (int i = currentIndex; i < input.length(); i++) {
            if (input.charAt(i) == '?') {
                for (char c : List.of('r', 'o', 'g', 'b', 'v', 'y')) {
                    String p = String.valueOf(patternSoFar) + c;
                    if (tryPattern(p, input) != null) {
                        return p;
                    }
                }
                var list = new ArrayList<String>();
                for (char c : List.of('r', 'o', 'g', 'b', 'v', 'y')) {
                    String p = String.valueOf(patternSoFar) + c;
                    String found = findPattern(input, new StringBuilder(p), i+1);
                    if (found != null) {
                        list.add(found);
                    }
                }
                return list.stream().sorted(Comparator.comparingInt(String::length)).findFirst().orElse(null);
            } else {
                patternSoFar.append(input.charAt(i));
            }
            if (tryPattern(patternSoFar.toString(), input) != null) {
                return patternSoFar.toString();
            }
        }
        if (tryPattern(patternSoFar.toString(), input) != null) {
            return patternSoFar.toString();
        }
        return null;
    }

    static long sizes(List<String> list) {
        long c = 0;
        for (String s : list) {
            c += findPattern(s).length();
        }
        return c;
    }
}
