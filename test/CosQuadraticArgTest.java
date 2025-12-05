public class CosQuadraticArgTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Cosine with Quadratic Argument ---");
        Variable x = new Variable("x");
        Node quadraticArg = new Power(x, 2);
        Node cosQuad = new Cos(quadraticArg);
        Node derivative = cosQuad.diff(x);
        
        System.out.println("f(x) = " + cosQuad);
        System.out.println("f'(x) = " + derivative);

        double xVal = Math.sqrt(Math.PI/2);
        x.setValue(xVal);
        double expected = -2 * xVal * Math.sin(xVal * xVal);
        double actual = derivative.evaluate();
        System.out.printf("f'(√(π/2)) = %f (expected: %f)%n", actual, expected);
    }
}
