public class Learn2  {
    public static void runtimeException()  throws Exception {
            throw new RuntimeException();
    }
	public static void main(String[] args) {
        try{
            runtimeException();
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("finally");
        }
    }
}