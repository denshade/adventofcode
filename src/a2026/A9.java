package a2026;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class A9 {
    enum BBool {
        Yes, No, Maybe
    }
    public static class Map {
        Terrain[][] terrains;
        Map(Terrain[][] terrains) {
            this.terrains = terrains;
        }



        Terrain guess(int y, int x) {
            //Only guess on unknown parts.
            if (terrains[y][x] != Terrain.Damaged) {
                throw new RuntimeException("Guessing on known tile "+ x +" "+ y );
            }
            var topTerrain = getTerrain(y - 1, x);
            var bottomTerrain = getTerrain(y + 1, x);
            var leftTerrain = getTerrain(y, x - 1);
            var rightTerrain = getTerrain(y, x + 1);
            List<Terrain> options = new ArrayList<>();
            // F
            if (no(topTerrain.hasOpeningToBottom()) && yes(bottomTerrain.hasOpeningToTop()) && no(leftTerrain.hasOpeningToRight()) && yes(rightTerrain.hasOpeningToLeft())) {
                options.add(Terrain.TopRight);
            }
            //|
            if (yes(topTerrain.hasOpeningToBottom()) && yes(bottomTerrain.hasOpeningToTop()) && no(leftTerrain.hasOpeningToRight()) && no(rightTerrain.hasOpeningToLeft())) {
                options.add(Terrain.Vertical);
            }
            //L
            if (yes(topTerrain.hasOpeningToBottom()) && no(bottomTerrain.hasOpeningToTop()) && no(leftTerrain.hasOpeningToRight()) && yes(rightTerrain.hasOpeningToLeft())) {
                options.add(Terrain.BottomRight);
            }
            //-
            if (no(topTerrain.hasOpeningToBottom()) && no(bottomTerrain.hasOpeningToTop()) && yes(leftTerrain.hasOpeningToRight()) && yes(rightTerrain.hasOpeningToLeft())) {
                options.add(Terrain.Horizontal);
            }
            //J
            if (yes(topTerrain.hasOpeningToBottom()) && no(bottomTerrain.hasOpeningToTop()) && yes(leftTerrain.hasOpeningToRight()) && no(rightTerrain.hasOpeningToLeft())) {
                options.add(Terrain.BottomLeft);
            }
            //7
            if (no(topTerrain.hasOpeningToBottom()) && yes(bottomTerrain.hasOpeningToTop()) && yes(leftTerrain.hasOpeningToRight()) && no(rightTerrain.hasOpeningToLeft())) {
                options.add(Terrain.TopLeft);
            }
            if (options.size() == 1) {
                return options.get(0);
            }

            return null;
        }

        void guessBoard(){
            boolean changes = true;
            while (changes) {
                changes = false;
                for (int y = 0; y < terrains.length; y++)
                    for (int x = 0; x < terrains[0].length; x++) {
                        if (terrains[y][x] == Terrain.Damaged) {
                            var guess = guess(y, x);
                            if (guess != null) {
                                terrains[y][x] = guess;
                                changes = true;
                            }
                        }
                    }

            }
            System.out.println(terrains);
        }

        BigInteger calculatePrice() {
            var cur = BigInteger.ZERO;
            for (int y = 0; y < terrains.length; y++) {
                for (int x = 0; x < terrains[0].length; x++) {
                  if (getTerrain(y, x) != Terrain.Obstruction && getTerrain(y, x) != Terrain.Damaged) {
                      cur = cur.add(calculatePositionFactor(y, x).multiply(BigInteger.valueOf(basePrintTime(getTerrain(y,x)))));
                  }
                }
            }
            return cur;
        }

        BigInteger calculatePositionFactor(int y, int x) {
            return BigInteger.valueOf(x).multiply(BigInteger.valueOf(1000)).add(BigInteger.valueOf(y + 1));
        }

        long basePrintTime(Terrain terrain) {
            return switch (terrain) {
                case Vertical -> 2;
                case Horizontal -> 3;
                case TopRight -> 5;
                case TopLeft -> 7;
                case BottomRight -> 11;
                case BottomLeft -> 13;
                default -> throw new IllegalArgumentException("cost of " + terrain);
            };
        }



        public static boolean yes(BBool b) {
            return b == BBool.Yes || b == BBool.Maybe;
        }
        public static boolean no(BBool b) {
            return b == BBool.No || b == BBool.Maybe;
        }

        Terrain getTerrain(int y, int x) {
            if (y < 0 || x < 0) {
                return Terrain.Obstruction;
            }
            if (y > terrains.length - 1 || x > terrains[0].length - 1) {
                return Terrain.Obstruction;
            }
            return terrains[y][x];
        }



        enum Terrain {
            Obstruction('#'), Damaged('.'), Vertical('|'), Horizontal('-'), TopRight('F'), TopLeft('7'), BottomRight('L'), BottomLeft('J');
            final char character;

            Terrain(char character) {
                this.character = character;
            }

            public String toString() {
                return character+"";
            }

            public BBool hasOpeningToRight() {
                return switch (this) {
                    case Terrain.Obstruction, Terrain.Vertical, Terrain.TopLeft, Terrain.BottomLeft -> BBool.No;
                    case Terrain.Damaged -> BBool.Maybe;
                    case Terrain.Horizontal, Terrain.BottomRight, Terrain.TopRight -> BBool.Yes;
                };
            }

            public BBool hasOpeningToLeft() {
                return switch (this) {
                    case Terrain.Obstruction, Terrain.Vertical, Terrain.TopRight, Terrain.BottomRight -> BBool.No;
                    case Terrain.Damaged -> BBool.Maybe;
                    case Terrain.Horizontal, Terrain.BottomLeft, Terrain.TopLeft -> BBool.Yes;
                };
            }

            public BBool hasOpeningToBottom() {
                return switch (this) {
                    case Terrain.Vertical, Terrain.TopRight, Terrain.TopLeft  -> BBool.Yes;
                    case Terrain.Obstruction, Terrain.BottomRight, Terrain.Horizontal, Terrain.BottomLeft -> BBool.No;
                    case Terrain.Damaged -> BBool.Maybe;
                };
            }

            public BBool hasOpeningToTop() {
                return switch (this) {
                    case Terrain.Vertical, Terrain.BottomRight, Terrain.BottomLeft -> BBool.Yes;
                    case Terrain.Obstruction,  Terrain.TopRight, Terrain.TopLeft, Terrain.Horizontal -> BBool.No;
                    case Terrain.Damaged -> BBool.Maybe;
                };
            }

            static Terrain fromChar(char character) {
                for (var t: Terrain.values()) {
                    if (t.character == character) {
                        return t;
                    }
                }
                return null;
            }
        }

        public static Map fromString(String s){
            var lines = s.split("\n");
            var terrains = new Terrain[lines.length][lines[0].length()];
            int y = 0;
            for (String line: lines) {
                int x = 0;
                for (char character: line.toCharArray()) {
                    terrains[y][x] = Terrain.fromChar(character);
                    x++;
                }
                y++;
            }
            return new Map(terrains);
        }
    }
}
