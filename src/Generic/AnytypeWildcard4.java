package Generic;

import java.util.ArrayList;
import java.util.List;

public class AnytypeWildcard4 {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>();
        a.add(3);
        UnknownType(a);

        List<Cat> s = new ArrayList<>();
        s.add(new Cat());
        UnknownType(s);
    }

    public static void UnknownType(List<?> mylist){
        System.out.println(mylist);
    }
}
