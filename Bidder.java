package auction;

//Bidder.java
public class Bidder extends User {
 public Bidder(String name, String email) {
     super(name, email);
 }

 @Override
 public void display() {
     System.out.println("Bidder #" + getId() + ": " + getName() + " <" + getEmail() + ">");
 }
}

