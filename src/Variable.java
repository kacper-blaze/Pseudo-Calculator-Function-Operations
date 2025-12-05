public class Variable extends Node {
    String name;
    Double value;
    
    Variable(String name) {
        this.name = name;
    }
    
    void setValue(double d) {
        value = d;
    }

    @Override
    double evaluate() {
        if (value == null) {
            throw new IllegalStateException("Variable " + name + " has no value assigned");
        }
        return sign * value;
    }

    @Override
    public String toString() {
        String sgn = sign < 0 ? "-" : "";
        return sgn + name;
    }

    @Override
    Node diff(Variable var) {
        if (var.name.equals(name)) {
            return new Constant(sign);
        }
        return new Constant(0);
    }

    @Override
    boolean isZero() {
        return value != null && value == 0;
    }
    
    @Override
    Node simplify() {
        return this;
    }
    
    @Override
    int getArgumentsCount() {
        return 1;
    }
}