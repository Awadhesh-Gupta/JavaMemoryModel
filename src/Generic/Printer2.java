package Generic;

import java.io.Serializable;

public class Printer2<T extends Animals > {
    // public class Printer2<T extends Animals & Serializable> {  //We should keep class first then interface while extending
    T x;
    public Printer2(T x){
        this.x = x;
    }

    public void print(){
        x.eat();
        System.out.println(x);
    }
}
