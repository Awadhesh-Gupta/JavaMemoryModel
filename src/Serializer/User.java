package Serializer;
import java.io.Serializable;
public class User implements Serializable{
    private static final long serialVersionUID = 1;
    public String name;
    transient String password;
    public void user(){
        System.out.println("Hello "+ name);
        System.out.println("Your password = "+ password);
    }
}
