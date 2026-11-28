public class Customer {
   private String customerId;
   private String name;
   private String email;
   private String phone;
   private String customerType;
   private static int numCustomer;
   
   public Customer (String name, String email, String phone, String customerType) {
      this.customerId = "C" + numCustomer;
      this.name = name;
      this.email = email;
      this.phone = phone;
      this.customerType = customerType;
      numCustomer++;
   }
   
   public Customer (Customer other) {
      this(other.name, other.email, other.phone, other.customerType);
   }    
   
   public String getCustomerId() { return customerId;}
   public String getName() { return name;} 
   public String getEmail() { return email;} 
   public String getPhone() { return phone;} 
   public String getCustomerType() { return customerType;} 
   
 }   