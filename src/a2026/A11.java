package a2026;

import java.math.BigInteger;
import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class A11 {
    interface Instruction {
        BigInteger execute(BigInteger acc);
    }

    interface Condition {
        boolean isSatisfied(BigInteger acc);
    }

    public static class GreaterThan implements Condition {
        private final BigInteger value;

        public GreaterThan(BigInteger value) {
            this.value = value;
        }
        @Override
        public boolean isSatisfied(BigInteger acc) {
            return acc.compareTo(value) > 0;
        }
    }

    public static class LessThan implements Condition {
        private final BigInteger value;

        public LessThan(BigInteger value) {
            this.value = value;
        }
        @Override
        public boolean isSatisfied(BigInteger acc) {
            return acc.compareTo(value) < 0;
        }
    }


    public static class Add implements Instruction{
        private final BigInteger numberToAdd;
        private final Condition condition;

        public Add(BigInteger numberToAdd, Condition condition){
            this.numberToAdd = numberToAdd;
            this.condition = condition;
        }

        @Override
        public BigInteger execute(BigInteger acc) {
            if (condition == null) return acc.add(numberToAdd);
            if (condition.isSatisfied(acc)) {
                return acc.add(numberToAdd);
            }
            return acc;
        }
    }

    public static class Sub implements Instruction {
        private final BigInteger numberToSubFrom;
        private final Condition condition;

        public Sub(BigInteger numberToSubFrom, Condition condition){
            this.numberToSubFrom = numberToSubFrom;
            this.condition = condition;
        }

        @Override
        public BigInteger execute(BigInteger acc) {
            if (condition == null) return numberToSubFrom.subtract(acc);
            if (condition.isSatisfied(acc)) {
                return numberToSubFrom.subtract(acc);
            }
            return acc;
        }
    }

    public static List<Instruction> parse(String program) {
        var instructions = new ArrayList<Instruction>();
        for (String line: program.split("\n")) {
            var values = line.split(" ");
            Condition condition = null;
            if (line.contains(">")) {
                condition = new GreaterThan(new BigInteger(values[8]));
            }
            if (line.contains("<")) {
                condition = new LessThan(new BigInteger(values[8]));
            }

            if (line.contains("= acc +")) {
                instructions.add(new Add(new BigInteger(values[4]), condition));
            }
            else {
                instructions.add(new Sub(new BigInteger(values[2]), condition));
            }
        }
        return instructions;
    }

    public static BigInteger calculate(String program, int input) {
        BigInteger acc = BigInteger.valueOf(input);
        var prog = parse(program);
        for (var instr: prog) {
            acc = instr.execute(acc);
        }
        return acc;
    }
}
