package Exceptionhandling;

class InvalidAgeException extends Exception{
    public InvalidAgeException(String msg){
        super(msg);
    }
}
class Learn4{

    public static void main(String[] args) {
        try
        {
            throw new InvalidAgeException("Hello");
        }
        catch (InvalidAgeException e)
        {
            System.out.println(e);
        }
    }
}