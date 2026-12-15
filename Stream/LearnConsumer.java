package Stream;

import java.util.function.Consumer;

public class LearnConsumer {
    public  static void main(String[] args) {
        Consumer<String> display = name -> System.out.println("Hello, " + name);
        display.accept("Gopal");
    }

}
