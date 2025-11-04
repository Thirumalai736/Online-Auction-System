package auction;

//User.java (abstract base class)
public abstract class User {
 private static int NEXT_ID = 1;
 private final int id;
 private String name;
 private String email;

 public User(String name, String email) {
     this.id = NEXT_ID++;
     setName(name);
     setEmail(email);
 }

 public int getId() { return id; }

 public String getName() { return name; }
 public void setName(String name) {
     if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name required");
     this.name = name.trim();
 }

 public String getEmail() { return email; }
 public void setEmail(String email) {
     if (email == null || !email.contains("@")) throw new IllegalArgumentException("Valid email required");
     this.email = email.trim();
 }

 public abstract void display();
}

