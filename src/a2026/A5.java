package a2026;

import java.util.List;

public class A5 {

    public enum Operation {
        BKSP, ADD9, DIV2, REP1TO9, OCT, NO_OP
    }
    //[9] [*9] [/2] [1->9] [oct] [bksp]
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

    public static int div2(int num) {
        return num / 2;
    }

    public static int replace1By9(int num) {
        return Integer.valueOf(String.valueOf(num).replaceAll("1", "9"));
    }

    public static int oct(int num) {
        return Integer.parseInt(Integer.toOctalString(num));
    }

    public static int doOperations(List<Operation> operations) {
        int current = 0;
        for (Operation operation: operations) {
            current = switch (operation) {
                case OCT -> oct(current);
                case ADD9 ->append9(current);
                case BKSP -> bksp(current);
                case DIV2 -> div2(current);
                case REP1TO9 -> replace1By9(current);
                case NO_OP -> current;
            };
        }
        return current;
    }


}
