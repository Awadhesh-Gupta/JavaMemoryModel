package Escapingreference;

public class Customer implements CustomerReadOnly {
    private String name;

    @Override
    public String getName(){
        return name;
    }
    public Customer(String name){
        this.name = name;
    }
    public Customer(Customer oldcustomer){
        this.name = oldcustomer.getName();
    }

    public void setName(String name){
        this.name = name;
    }

    @Override
    public String toString(){
        return name;
    }

}
