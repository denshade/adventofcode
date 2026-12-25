package a2026;

import java.util.Comparator;
import java.util.List;

public class A4 {
    public static String tryPattern(String patternSoFar, String input) {
        if (patternSoFar.isEmpty()) return null;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) != '?' && patternSoFar.charAt(i % patternSoFar.length()) != input.charAt(i)) {
                return null;
            }
        }
        return patternSoFar;
    }
    public static String findPattern(String input) {
        return findPattern(input, new StringBuilder(), 0);
    }
    public static String findPattern(String input, StringBuilder patternSoFar, int currentIndex) {
        if (tryPattern(patternSoFar.toString(), input) != null) {
            return patternSoFar.toString();
        }
        for (int i = currentIndex; i < input.length(); i++) {
            if (input.charAt(i) == '?') {
                String pR = findPattern(input, new StringBuilder(patternSoFar).append('r'), i + 1);
                String pO = findPattern(input, new StringBuilder(patternSoFar).append('o'), i + 1);
                String pG = findPattern(input, new StringBuilder(patternSoFar).append('g'), i + 1);
                String pB = findPattern(input, new StringBuilder(patternSoFar).append('b'), i + 1);
                String pV = findPattern(input, new StringBuilder(patternSoFar).append('v'), i + 1);
                var l = List.of(pR, pO, pG, pB, pV);
                return l.stream().sorted(Comparator.comparingInt(String::length)).findFirst().get();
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
}
