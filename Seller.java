package auction;

//Seller.java
public class Seller extends User {
 public Seller(String name, String email) {
     super(name, email);
 }

 @Override
 public void display() {
     System.out.println("Seller #" + getId() + ": " + getName() + " <" + getEmail() + ">");
 }
}

