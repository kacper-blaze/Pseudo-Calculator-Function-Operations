static void buildAndPrint(){
    Variable x = new Variable("x");
    Node exp = new Sum()
            .add(2.1,new Power(x,3))
            .add(new Power(x,2))
            .add(-2,x)
            .add(7);
    System.out.println(exp.toString());

}

static void buildAndEvaluate(){
    Variable x = new Variable("x");
    Node exp = new Sum()
            .add(new Power(x,3))
            .add(-2,new Power(x,2))
            .add(-1,x)
            .add(2);
    for(double v=-5;v<5;v+=0.1){
        x.setValue(v);
        System.out.printf(Locale.US,"f(%f)=%f\n",v,exp.evaluate());
    }
}

static void defineCircle(){
    Variable x = new Variable("x");
    Variable y = new Variable("y");
    Node circle = new Sum()
            .add(new Power(x,2))
            .add(new Power(y,2))
            .add(8,x)
            .add(4,y)
            .add(16);
    System.out.println(circle.toString());

    double xv = 100*(Math.random()-.5);
    double yv = 100*(Math.random()-.5);
    x.setValue(xv);
    y.setValue(yv);
    double fv = circle.evaluate();
    System.out.print(String.format("Punkt (%f;%f) leży %s koła %s",xv,yv,(fv<0?"wewnątrz":"na zewnątrz"),circle.toString()));
}

static void bisection0(){
    Variable x = new Variable("x");
    Node exp = new Sum()
            .add(new Power(x,3))
            .add(-8);
    double a = 0;
    double b = 3;
    x.setValue(a);
    double fa = exp.evaluate();
    x.setValue(b);
    double fb = exp.evaluate();
    while (Math.abs(b-a)>0.0001){
        double c = (a+b)/2;
        x.setValue(c);
        double fc = exp.evaluate();
        if (fc==0){
            System.out.println("x="+c);
            return;
        }
        if (fa*fc < 0) {
            b = c;
            fb = fc;
        } else {
            a = c;
            fa = fc;
        }
    }
    System.out.printf("x=%.4f%n", (a+b)/2);
}

static void pointsInCircle(){
    Variable x = new Variable("x");
    Variable y = new Variable("y");
    Node circle = new Sum()
            .add(new Power(x,2))
            .add(new Power(y,2))
            .add(8,x)
            .add(4,y)
            .add(16);

    int n = 1;
    System.out.println(circle.toString());
    System.out.println("\npunkty lezace wewnatrz kola:\n");
    while (n < 101){
        double xv = 100*(Math.random()-.5);
        double yv = 100*(Math.random()-.5);
        x.setValue(xv);
        y.setValue(yv);
        double fv = circle.evaluate();
        if (fv < 0) {
            System.out.printf("%d. Punkt (%.2f;%.2f)%n", n, xv, yv);
            n++;
        }
    }
}

static void diffPoly() {
    Variable x = new Variable("x");
    Node exp = new Sum()
            .add(2,new Power(x,3))
            .add(new Power(x,2))
            .add(-2,x)
            .add(7);
    System.out.print("exp=");
    System.out.println(exp.toString());

    Node d = ((Sum) exp).diffVanilla(x);
    System.out.print("d(exp)/dx=");
    System.out.println(d.toString());
}

static void diffCircle() {
    Variable x = new Variable("x");
    Variable y = new Variable("y");
    Node circle = new Sum()
            .add(new Power(x,2))
            .add(new Power(y,2))
            .add(8,x)
            .add(4,y)
            .add(16);
    System.out.print("f(x,y)=");
    System.out.println(circle.toString());

    Node dx = circle.diff(x);
    System.out.print("d f(x,y)/dx=");
    System.out.println(dx.toString());
    System.out.print("d f(x,y)/dy=");
    Node dy = circle.diff(y);
    System.out.println(dy.toString());

}

void main() {
//    buildAndPrint();
//    buildAndEvaluate();
//    defineCircle();
//    bisection0();
//    pointsInCircle();
//    diffPoly();
//    diffCircle();
}
