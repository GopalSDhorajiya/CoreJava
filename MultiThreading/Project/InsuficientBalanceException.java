package MultiThreading.Project;

public class InsuficientBalanceException extends  RuntimeException {
    InsuficientBalanceException(String e) {
        System.out.println(e);
    }
}
