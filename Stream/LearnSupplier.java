package Stream;

import java.util.function.Supplier;

public class LearnSupplier {
    public  static void main(String[] args) {

        Supplier<Double> randomValue = Math::random;
        System.out.println(randomValue.get());

        // Define a supplier for object creation
        Supplier<StringBuilder> supplier = StringBuilder::new;

        // Create objects on demand
        StringBuilder sb1 = supplier.get();
        StringBuilder sb2 = supplier.get();

        sb1.append("Java");
        sb2.append("Programming");

        System.out.println(sb1);
        System.out.println(sb2);
    }
}
