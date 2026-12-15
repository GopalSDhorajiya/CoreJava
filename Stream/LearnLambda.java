package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Consumer;

class LearnLambda
{
	public static void main(String[] args)
	{
		// Lambda expression with zero parameters
		Runnable task = () -> System.out.println("Hello Java");

		// Execute the lambda expression
		task.run();

		Consumer<String> message = name -> System.out.println("Hello " + name);

		message.accept("Geeks");

		// Compare two integers
		BiPredicate<Integer, Integer> greater = (a, b) -> a > b;

		System.out.println(greater.test(10, 5));

		List<String> names = Arrays.asList("Akshat", "Ram", "Nisha", "Anu");

		// Filter and transform names
		names.stream().filter(name -> name.startsWith("A"))
				.map(name -> name.toUpperCase())
				.forEach(System.out::println);
	}
}