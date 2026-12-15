package Stream;

import java.sql.SQLOutput;
import java.util.function.Predicate;

class LearnPredicates{
    public  static void main(String args[]){
        Predicate<Integer> iseven = (n -> n%2 == 0);
        Predicate<Integer> odd = (n -> n%2 == 1);
        System.out.println(iseven.test(4));
        System.out.println(iseven.test(3));
        System.out.println(iseven.and(odd).test(5));
        System.out.println(Predicate.isEqual("Gopal").test("Gopal"));
        System.out.println(iseven.negate().test(5));
        System.out.println(Predicate.not(String::isEmpty).test("geee"));
        Predicate<Integer> isDivisibleBy3 =
                n -> n % 3 == 0;

        System.out.println(Predicate.not(isDivisibleBy3).test(1));
    }
}