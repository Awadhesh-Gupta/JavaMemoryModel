package Generic;

import java.util.ArrayList;

public class GenericMain2 {
    public static void main(String[] args) {
        Printer2<Cat> p1 = new Printer2<>(new Cat());
        p1.print();

        Printer2<Dog> p2 = new Printer2<>(new Dog());
        p2.print();

        ArrayList<Cat> cats = new ArrayList<>();
        cats.add(new Cat());


    }
}
