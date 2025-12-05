import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Constant extends Node {
    final double value;
    
    Constant(double value) {
        this.value = Math.abs(value);
        this.sign = value < 0 ? -1 : 1;
    }

    @Override
    double evaluate() {
        return sign * value;
    }

    @Override
    public String toString() {
        if (value == 0) return "0";
        
        String sgn = sign < 0 ? "-" : "";

        if (value == (int) value) {
            return sgn + (int) value;
        }

        DecimalFormat format = new DecimalFormat("0.#####", new DecimalFormatSymbols(Locale.US));
        return sgn + format.format(value);
    }

    @Override
    Node diff(Variable var) {
        return new Constant(0);
    }

    @Override
    boolean isZero() {
        return value == 0;
    }
    
    @Override
    Node simplify() {
        return this;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Constant)) return false;
        Constant other = (Constant) obj;
        return Double.compare(value * sign, other.value * other.sign) == 0;
    }
    
    @Override
    public int hashCode() {
        return Double.hashCode(value * sign);
    }
}