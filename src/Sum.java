import java.util.ArrayList;
import java.util.List;

public class Sum extends Node {

    List<Node> args = new ArrayList<>();

    Sum(){}

    Sum(Node n1, Node n2){
        args.add(n1);
        args.add(n2);
    }


    Sum add(Node n) {
        if (!n.isZero()) {
            args.add(n);
        }
        return this;
    }

    Sum add(double c) {
        if (c != 0) {
            args.add(new Constant(c));
        }
        return this;
    }

    Sum add(double c, Node n) {
        if (c == 0 || n.isZero()) {
            return this;
        }
        if (c == 1) {
            return add(n);
        }
        Node mul = new Prod(c, n);
        return add(mul);
    }

    @Override
    double evaluate() {
        double result = 0;
        for(Node n : args) {
            result += n.evaluate();
        }
        return sign * result;
    }
    
    int getArgumentsCount() { 
        return args.size(); 
    }

    public String toString() {
        if (args.isEmpty()) return "";
        
        StringBuilder b = new StringBuilder();
        if (sign < 0) b.append("-");

        boolean needsBrackets = sign < 0 && args.size() > 1;
        if (needsBrackets) b.append("(");

        boolean first = true;
        for (Node n : args) {
            if (!first) b.append(" + ");
            String term = n.toString();
            if (n.getSign() < 0 && !term.startsWith("(")) {
                b.append("(").append(term).append(")");
            } else {
                b.append(term);
            }
            first = false;
        }
        
        if (needsBrackets) b.append(")");
        return b.toString();
    }

    Node diff(Variable var) {
        Sum r = new Sum();
        for (Node n : args) {
            Node diff = n.diff(var);
            if (!diff.isZero()) {
                r.add(diff);
            }
        }
        return r.simplify();
    }

    Node diffVanilla(Variable var) {
        Sum r = new Sum();
        for(Node n:args){
            r.add(n.diff(var));
        }
        return r;
    }

    boolean isZero() {
        return args.isEmpty() || super.isZero();
    }
    
    Node simplify() {
        if (args.isEmpty()) {
            return new Constant(0);
        }
        if (args.size() == 1) {
            return args.get(0);
        }

        List<Node> simplifiedArgs = new ArrayList<>();
        double constantSum = 0;
        
        for (Node arg : args) {
            Node simplified = arg.simplify();
            if (simplified instanceof Constant) {
                constantSum += simplified.evaluate();
            } else if (!simplified.isZero()) {
                simplifiedArgs.add(simplified);
            }
        }

        if (constantSum != 0) {
            simplifiedArgs.add(0, new Constant(constantSum));
        }

        if (simplifiedArgs.isEmpty()) {
            return new Constant(0);
        }
        if (simplifiedArgs.size() == 1) {
            return simplifiedArgs.get(0);
        }

        Sum result = new Sum();
        for (Node arg : simplifiedArgs) {
            result.args.add(arg);
        }
        return result;
    }
}