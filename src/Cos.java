public class Cos extends Node {
    Node arg;
    int sign;
    
    public Cos(Node n) {
        this(n, 1);
    }
    
    public Cos(Node n, int sign) {
        arg = n;
        this.sign = sign;
    }
    
    @Override
    double evaluate() {
        return sign * Math.cos(arg.evaluate());
    }
    
    @Override
    int getArgumentsCount() {
        return 1;
    }
    
    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if (sign < 0) b.append("-");
        b.append("cos(");
        b.append(arg.toString());
        b.append(")");
        return b.toString();
    }
    
    @Override
    Node diff(Variable var) {
        return new Prod(-sign, new Prod(new Sin(arg), arg.diff(var)));
    }
}
