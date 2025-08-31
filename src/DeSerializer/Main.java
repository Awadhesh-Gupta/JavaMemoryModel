package DeSerializer;
import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException,ClassNotFoundException{

        Serializer.User user = null;

        FileInputStream FileIn = new FileInputStream("D:\\Projects\\Memorymodel\\UserInfo.ser");
        ObjectInputStream in = new ObjectInputStream(FileIn);
        user = (Serializer.User) in.readObject();
        in.close();
        FileIn.close();
        System.out.println(user.name);
        //System.out.println(user.password);  Since used transient keyword which prevents from accessing
        user.user();
        long serialVersionUID = ObjectStreamClass.lookup(user.getClass()).getSerialVersionUID();
        System.out.println(serialVersionUID);
    }
}
