public class CosLinearArgTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Cosine with Linear Argument ---");
        Variable x = new Variable("x");
        Node linearArg = new Sum().add(2, x).add(3);
        Node cosLinear = new Cos(linearArg);
        Node derivative = cosLinear.diff(x);
        
        System.out.println("f(x) = " + cosLinear);
        System.out.println("f'(x) = " + derivative);

        x.setValue(0);
        double expected = -2 * Math.sin(3);
        double actual = derivative.evaluate();
        System.out.printf("f'(0) = %f (expected: %f)%n", actual, expected);
    }
}
