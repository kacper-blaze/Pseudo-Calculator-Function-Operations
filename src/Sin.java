import java.lang.Math;

public class Sin extends Node {
    Node arg;
    
    Sin(Node n) {
        arg = n;
    }

    @Override
    double evaluate() {
        return sign * Math.sin(arg.evaluate());
    }

    @Override
    int getArgumentsCount() {
        return 1;
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if (sign < 0) b.append("-");
        b.append("sin(");
        b.append(arg.toString());
        b.append(")");
        return b.toString();
    }

    @Override
    Node diff(Variable var) {
        return new Prod(sign).mul(new Cos(arg)).mul(arg.diff(var));
    }
}
