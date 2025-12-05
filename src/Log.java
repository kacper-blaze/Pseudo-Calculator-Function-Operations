public class Log extends Node {
    Node arg;
    
    Log(Node n) {
        if (n.evaluate() <= 0) {
            throw new IllegalArgumentException("Logarithm argument must be positive");
        }
        arg = n;
    }

    @Override
    double evaluate() {
        return sign * Math.log(arg.evaluate());
    }

    @Override
    int getArgumentsCount() {
        return 1;
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if (sign < 0) b.append("-");
        b.append("log(");
        b.append(arg.toString());
        return b.toString();
    }

    @Override
    Node diff(Variable var) {
        return new Prod(sign).mul(new Power(arg, -1)).mul(arg.diff(var));
    }
}
