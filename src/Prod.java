import java.util.ArrayList;
import java.util.List;

public class Prod extends Node {
    List<Node> args = new ArrayList<>();

    Prod() {}

    Prod(Node n1) {
        args.add(n1);
    }

    Prod(double c) {
        this(new Constant(c));
    }

    Prod(Node n1, Node n2) {
        args.add(n1);
        args.add(n2);
    }

    Prod(double c, Node n) {
        this(new Constant(c), n);
    }

    Prod mul(Node n) {
        args.add(n);
        return this;
    }

    Prod mul(double c) {
        return this.mul(new Constant(c));
    }

    @Override
    double evaluate() {
        double result = 1;
        for (Node n : args) {
            result *= n.evaluate();
        }
        return sign * result;
    }

    int getArgumentsCount() {
        return args.size();
    }

    @Override
    public String toString() {
        if (args.isEmpty()) return "";

        StringBuilder b = new StringBuilder();
        if (sign < 0) b.append("-");

        List<Node> constants = new ArrayList<>();
        List<Node> trailingOnes = new ArrayList<>();
        List<Node> nonConstants = new ArrayList<>();

        for (Node node : args) {
            if (node instanceof Constant) {
                Constant c = (Constant) node;
                if (c.value == 1) {
                    trailingOnes.add(c);
                } else {
                    constants.add(c);
                }
            } else {
                nonConstants.add(node);
            }
        }

        boolean first = true;
        for (Node c : constants) {
            if (!first || sign < 0) b.append("*");
            b.append(c.toString());
            first = false;
        }

        for (Node n : nonConstants) {
            if (!first || sign < 0) b.append("*");
            b.append(n.toString());
            first = false;
        }

        for (Node c : trailingOnes) {
            if (!first || sign < 0) b.append("*");
            b.append(c.toString());
            first = false;
        }

        return b.toString();
    }

    @Override
    Node diff(Variable var) {
        Sum result = new Sum();
        
        for (int i = 0; i < args.size(); i++) {
            Node current = args.get(i);
            Node diff = current.diff(var);
            
            if (diff.isZero()) {
                continue;
            }
            
            Prod term = new Prod();
            term.mul(diff);

            for (int j = 0; j < args.size(); j++) {
                if (j != i) {
                    term.mul(args.get(j));
                }
            }
            
            result.add(term);
        }

        if (sign < 0) {
            result.sign = -1;
        }
        
        return result.simplify();
    }

    Node diffVanilla(Variable var) {
        Sum result = new Sum();
        
        for (int i = 0; i < args.size(); i++) {
            Prod term = new Prod();

            for (int j = 0; j < args.size(); j++) {
                Node factor = args.get(j);
                if (j == i) {
                    term.mul(factor.diff(var));
                } else {
                    term.mul(factor);
                }
            }

            result.add(term);
        }

        if (sign < 0) {
            result.sign = -1;
        }
        
        return result;
    }
    
    @Override
    boolean isZero() {
        return args.isEmpty() || super.isZero();
    }
    
    @Override
    Node simplify() {
        if (args.isEmpty()) {
            return new Constant(0);
        }
        if (args.size() == 1) {
            return args.get(0);
        }

        List<Node> simplifiedArgs = new ArrayList<>();
        double constantProduct = 1.0;
        
        for (Node arg : args) {
            Node simplified = arg.simplify();
            
            if (simplified.isZero()) {
                return new Constant(0);
            }
            
            if (simplified instanceof Constant) {
                constantProduct *= simplified.evaluate();
            } else if (simplified instanceof Prod) {
                Prod prod = (Prod) simplified;
                for (Node nestedArg : prod.args) {
                    if (nestedArg instanceof Constant) {
                        constantProduct *= nestedArg.evaluate();
                    } else {
                        simplifiedArgs.add(nestedArg);
                    }
                }
            } else {
                simplifiedArgs.add(simplified);
            }
        }

        if (constantProduct == 0) {
            return new Constant(0);
        }

        Prod result = new Prod();

        if (constantProduct != 1.0) {
            result.mul(new Constant(constantProduct));
        }

        for (Node arg : simplifiedArgs) {
            result.mul(arg);
        }

        if (result.args.isEmpty()) {
            return new Constant(1);
        }
        if (result.args.size() == 1) {
            return result.args.get(0);
        }
        
        return result;
    }
}