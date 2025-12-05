import java.text.DecimalFormat;

public class Power extends Node {
    double p;
    Node arg;
    Power(Node n,double p){
        arg = n;
        this.p = p;
    }

    @Override
    double evaluate() {
        double argVal = arg.evaluate();
        return sign * Math.pow(argVal, p);
    }


    int getArgumentsCount(){return 1;}


    @Override
    public String toString() {
        if (p == 0) return "1";
        if (p == 1) return arg.toString();
        
        StringBuilder b = new StringBuilder();
        if (sign < 0) b.append("-");
        
        boolean needsBrackets = arg.getSign() < 0 || arg.getArgumentsCount() > 1;
        
        if (needsBrackets) b.append("(");
        b.append(arg.toString());
        if (needsBrackets) b.append(")");

        if (p == 1) {
            return b.toString();
        }
        
        b.append("^");

        if (p == (int) p) {
            b.append((int) p);
        } else {
            DecimalFormat df = new DecimalFormat("#.#####");
            b.append(df.format(p));
        }
        
        return b.toString();
    }

    Node diff(Variable var) {
        Node diff = arg.diff(var);
        if (diff.isZero()) {
            return new Constant(0);
        }
        
        if (p == 0) {
            return new Constant(0);
        } else if (p == 1) {
            return diff;
        }
        
        Node power = new Power(arg, p - 1);
        Prod result = new Prod(p, power);
        result.mul(diff);
        
        return result.simplify();
    }

    @Override
    boolean isZero() {
        return arg.isZero() && p > 0;
    }
    
    @Override
    Node simplify() {
        Node simplifiedBase = arg.simplify();

        if (simplifiedBase.isZero()) {
            return new Constant(0);
        }
        
        if (p == 0) {
            return new Constant(1);
        } else if (p == 1) {
            return simplifiedBase;
        }

        if (simplifiedBase instanceof Constant) {
            double value = Math.pow(simplifiedBase.evaluate(), p);
            return new Constant(sign * value);
        }

        if (simplifiedBase instanceof Power) {
            Power basePower = (Power) simplifiedBase;
            double newExponent = basePower.p * p;
            return new Power(basePower.arg, newExponent).simplify();
        }

        if (simplifiedBase != arg) {
            return new Power(simplifiedBase, p);
        }
        
        return this;
    }
}