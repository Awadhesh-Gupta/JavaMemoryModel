package Generic;

import java.util.ArrayList;
import java.util.List;

public class BoundedWildcard5 {
    public static void main(String[] args) {
       /* List<Integer> a = new ArrayList<>();
        a.add(3);
        printList(a);   This can't be done coz Integer not extends Animals class by extending Animals wildcard bounds datatype to only class which extends Animals class*/

        List<Cat> s = new ArrayList<>();  //This is possible bcoz Cat extends Animals class
        s.add(new Cat());
        printList(s);

        List<Dog> b = new ArrayList<>();
        b.add(new Dog());
        printList(b);

    }
    public static void printList(List<? extends Animals> mylist){
        System.out.println(mylist);
    }
}
