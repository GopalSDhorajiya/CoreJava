import java.util.*;
class List1{
    public static  void main(String args[]){
        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(90);
        list.add(80);

        System.out.println(list);

        System.out.println(list.get(1)); // assess index

        list.set(1,6);

        System.out.println(list);

        list.remove(2);

        System.out.println(list);

        System.out.println(list.contains(7));

        System.out.println(list.indexOf(90)); // finding index or -1

        System.out.println(list.lastIndexOf(7));
    }
}