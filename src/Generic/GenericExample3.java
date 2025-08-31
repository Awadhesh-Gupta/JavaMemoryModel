package Generic;

public class GenericExample3 {
    public static void main(String[] args) {
        Gnric("Hari",5);
        Gnric(5,"Hari");
    }

    public static <T,V> void Gnric(T a, V b){
        System.out.print(a + " ");
        System.out.println(b);
    }
}
