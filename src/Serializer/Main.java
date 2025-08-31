package Serializer;
import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException {
        User us = new User();
        us.name= "Awadhesh";
        us.password = "12345";

        FileOutputStream fileOut = new FileOutputStream("UserInfo.ser");
        ObjectOutputStream out = new ObjectOutputStream(fileOut);
        out.writeObject(us);
        out.close();
        fileOut.close();

        System.out.println("Object Info Saved!");

        long serialVersionUID = ObjectStreamClass.lookup(us.getClass()).getSerialVersionUID();
        System.out.println(serialVersionUID);
    }
}
