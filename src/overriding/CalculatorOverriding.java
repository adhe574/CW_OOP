package overriding;

public class CalculatorOverriding {
    public String getType() {
        return "I am a Calculator";
    }

    public double divide(double a, double b) {
        if (b==0) {
            return Double.NaN; //mengembalikan NaN jika pembagi adalah nol
        }
        return a / b; //mengembalikan hasil pembagian
    }

    public static class ScientificCalculator extends CalculatorOverriding {
        @Override 
        public String getType() { 
            return "I am a Scientific Calculator"; //mengembalikan tipe kalkulator ilmiah
        }

        @Override
        public double divide(double a, double b) {
            if (b==0) {
                return Double.POSITIVE_INFINITY; //mengembalikan Infinity jika pembagi adalah nol
            }
            return a / b; //mengembalikan hasil pembagian
        }
    }
}