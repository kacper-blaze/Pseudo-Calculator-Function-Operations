public class CosBasicTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Basic Cosine Differentiation ---");
        Variable x = new Variable("x");
        Node cosX = new Cos(x);
        Node derivative = cosX.diff(x);
        
        System.out.println("f(x) = " + cosX);
        System.out.println("f'(x) = " + derivative);

        x.setValue(Math.PI/2);
        System.out.printf("f'(π/2) = %f%n", derivative.evaluate());
    }
}
