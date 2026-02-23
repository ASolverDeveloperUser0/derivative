public class Math {
    public static double derivative(FunctionX function, double x){ // производная по dx
        double dx = 1e-7;
       return ((function.f(x + dx) - function.f(x)) / dx) - dx;
    }

    public static Function derivative(Function function, int index){ // частная производная
        double dx = 1e-7;
        return (f) -> {
            double[] ftn = f.clone();
            f[index] = f[index] + dx;
           return ((function.f(f) - function.f(ftn)) / dx) - dx;
        };
    }
}

