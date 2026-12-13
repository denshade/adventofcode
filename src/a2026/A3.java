package a2026;

public class A3 {
    public static long numberSquares(String board){
        var lines = board.split("\n");
        boolean[][] trees = new boolean[lines.length][lines[0].length()];
        for (int y = 0; y < lines.length; y++) {
            for (int x = 0; x < lines[0].length(); x++) {
                trees[y][x] = lines[y].charAt(x) == '#';
            }
        }
        int squares = 0;
        for (int y = 0; y < trees.length; y++) {
            for (int x = 0; x < trees[0].length; x++) {
               if (trees[y][x]) {
                   squares += trySquares(trees, x, y);
               }
            }
        }
        return squares;
    }

    private static long trySquares(boolean[][] trees, int x, int y) {
        int counter = 0;
        for (int w = 1; w < trees.length; w++) {
            if (x + w >= trees[x].length || y + w >= trees.length) {
                break;
            }
            if (trees[y + w][x] && trees[y + w][x + w] && trees[y][x + w]) {
                counter++;
            }
        }
        return counter;
    }
}
