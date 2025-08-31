package Generic;

public class Printer1<T> {
    T val;
    public Printer1(T val){
        this.val = val;
    }
    public void print(){
        System.out.println(val);
    }
}
