package Escapingreference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CustomerRecords implements Iterable<Customer>{
    private Map<String,Customer> records;
    public CustomerRecords(){
        this.records = new HashMap<String,Customer>();
    }

    public void addCustomer(Customer c){
        this.records.put(c.getName(),c);
    }

    /*public  Map<String,Customer> getCustomers(){
        return new HashMap<String,Customer>(this.records)
    }
    This method returns the copy of records by creating a new hashmap and changing on this won't affect the original one
    */
    public Map<String, Customer> getCustomers(){
        return  Collections.unmodifiableMap(this.records);  //this is Collections method which doesn't allow to modify
    }

    public Iterator<Customer> iterator(){
        return records.values().iterator();
    }

    public Customer getCustomerByName(String name){
        return new Customer(this.records.get(name));
    }
    /*public CustomerReadOnly getCustomerByName(String name){
        return this.records.get(name);
    }*/
}
