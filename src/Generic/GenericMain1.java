package Generic;

public class GenericMain1 {
    public static void main(String[] args) {
        Printer1<String> p1 = new Printer1<>("Hi");
        p1.print();
        Printer1<Integer> p2 = new Printer1<>(25);
        p2.print();
        Printer1<Double> p3 = new Printer1<>(34.234);
        p3.print();

    }
}
