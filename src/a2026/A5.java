package a2026;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class A5 {

    public enum Operation {
        BKSP, ADD8, ADD9, DIV2, REP1TO9, OCT, NO_OP, MUL9, MUL7, MUL8, REP0TO1
    }
    //[9] [*9] [/2] [1->9] [oct] [bksp]
    // [*7] [*8] [bksp] [0->1] [1->9] [oct] [8] [/2] [9]
    public static int bksp(int num) {
        if (num < 9) {
            return 0;
        }
        return num / 10;
    }

    public static int append9(int num) {
        if (num == 0) {
            return 9;
        }
        return num * 10 + 9;
    }

    public static int append8(int num) {
        if (num == 0) {
            return 8;
        }
        return num * 10 + 8;
    }

    public static int mul7(int num) {
        return num * 7;
    }
    public static int mul8(int num) {
        return num * 8;
    }

    public static int replace0By1(int num) {
        return Integer.valueOf(String.valueOf(num).replaceAll("0", "1"));
    }

    public static int mul9(int num) {
        return num * 9;
    }

    public static int div2(int num) {
        return num / 2;
    }

    public static int replace1By9(int num) {
        return Integer.valueOf(String.valueOf(num).replaceAll("1", "9"));
    }

    public static int oct(int num) {
        return Integer.parseInt(Integer.toOctalString(num));
    }

    public static long doOperations(List<Operation> operations) {
        int current = 0;
        for (Operation operation: operations) {
            current = switch (operation) {
                case OCT -> oct(current);
                case ADD8 -> append8(current);
                case ADD9 -> append9(current);
                case BKSP -> bksp(current);
                case DIV2 -> div2(current);
                case REP1TO9 -> replace1By9(current);
                case NO_OP -> current;
                case MUL9 -> mul9(current);
                case MUL7 -> mul7(current);
                case MUL8 -> mul8(current);
                case REP0TO1 -> replace0By1(current);
            };
        }
        return current;
    }

    public static long sumOptions(List<Operation> availableOperations) {
        Set<Long> solutions = new HashSet<>();
        for (var op1: availableOperations) {
            for (var op2: availableOperations) {
                for (var op3: availableOperations) {
                    solutions.add(doOperations(List.of(op1, op2, op3)));
                }

            }
        }
        return solutions.stream().reduce(0L, Long::sum);
    }


}
