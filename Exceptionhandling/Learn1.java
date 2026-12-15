// Exception occur by user error, programmer error or physical resources
// checked - at compile time and must be handled by programmer
// unchecked - at runtime
// error - not a exception, ( stack overflow )

public class Learn1{

    public static  void main(String[] args){
        int a[] = new int[2];
//        System.out.println(a[3]); // exception occurs
        try {
            System.out.println(a[3]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e);
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
            System.out.println(e.getCause());
            System.out.println(e.toString());
            e.printStackTrace(System.out);
        }
    }
}