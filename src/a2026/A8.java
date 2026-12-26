package a2026;

public class A8 {
    public static String getPassword(String seed, int start, int width) {
        StringBuilder current = new StringBuilder(seed);
        int step = 1;
        while (current.length() < start + width) {
            var r = new StringBuilder(current.substring(step - 1, step + step - 1));
            current.append(r.reverse());
            step++ ;
        }
        return current.substring(start - 1, start + width - 1);
    }

    private static char[] reverse(String substring) {

        return null;
    }
}
