package Escapingreference;

public class Main {
    public static void main(String[] args) {
        CustomerRecords records = new CustomerRecords();

        records.addCustomer(new Customer("John"));
        records.addCustomer(new Customer("Simon"));

        //records.getCustomers().clear();

        Customer john = records.getCustomerByName("John");
        //CustomerReadOnly john = records.getCustomerByName("John");
        System.out.println(john);

        for(Customer next: records.getCustomers().values()){
            System.out.println(next);
        }

        // john.setName("Derek"); since calling CustomerReadOnly we can,t use this method as on interfacethere is no setName method
        System.out.println(john);

        for(Customer next: records.getCustomers().values()){
            System.out.println(next);
        }
    }



}
