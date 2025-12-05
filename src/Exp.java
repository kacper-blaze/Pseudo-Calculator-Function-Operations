public class Exp extends Node {
    Node arg;
    
    Exp(Node n) {
        arg = n;
    }

    @Override
    double evaluate() {
        return sign * Math.exp(arg.evaluate());
    }

    @Override
    int getArgumentsCount() {
        return 1;
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if (sign < 0) b.append("-");
        b.append("exp(");
        b.append(arg.toString());
        b.append(")");
        return b.toString();
    }

    @Override
    Node diff(Variable var) {
        return new Prod(new Prod(sign, new Exp(arg)), arg.diff(var));
    }
}
