package auction;

//AuctionItem.java
public class AuctionItem {
 private static int NEXT_ID = 1;
 private final int itemId;
 private String title;
 private String description;
 private double reservePrice; // minimum acceptable price (optional)

 public AuctionItem(String title, String description, double reservePrice) {
     this.itemId = NEXT_ID++;
     setTitle(title);
     setDescription(description);
     setReservePrice(reservePrice);
 }

 public int getItemId() { return itemId; }

 public String getTitle() { return title; }
 public void setTitle(String title) {
     if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Title required");
     this.title = title.trim();
 }

 public String getDescription() { return description; }
 public void setDescription(String desc) {
     this.description = (desc == null ? "" : desc.trim());
 }

 public double getReservePrice() { return reservePrice; }
 public void setReservePrice(double reservePrice) {
     if (reservePrice < 0) throw new IllegalArgumentException("Reserve price >= 0");
     this.reservePrice = reservePrice;
 }

 public void display() {
     System.out.println("Item #" + itemId + " - " + title + " (Reserve: " + reservePrice + ")");
     System.out.println("  " + description);
 }
}

