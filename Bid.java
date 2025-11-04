package auction;

//Bid.java
import java.time.LocalDateTime;

public class Bid {
 private static int NEXT_ID = 1;
 private final int bidId;
 private final Auction auction;    // link to auction
 private final Bidder bidder;      // link to bidder
 private final double amount;
 private final LocalDateTime timestamp;

 public Bid(Auction auction, Bidder bidder, double amount, LocalDateTime timestamp) {
     if (auction == null) throw new IllegalArgumentException("Auction required");
     if (bidder == null) throw new IllegalArgumentException("Bidder required");
     if (amount <= 0) throw new IllegalArgumentException("Bid amount must be positive");
     if (timestamp == null) throw new IllegalArgumentException("Timestamp required");

     this.bidId = NEXT_ID++;
     this.auction = auction;
     this.bidder = bidder;
     this.amount = amount;
     this.timestamp = timestamp;
 }

 public int getBidId() { return bidId; }
 public Auction getAuction() { return auction; }
 public Bidder getBidder() { return bidder; }
 public double getAmount() { return amount; }
 public LocalDateTime getTimestamp() { return timestamp; }

 public void display() {
     System.out.println("Bid #" + bidId + " by Bidder#" + bidder.getId() + " amount: " + amount + " at " + timestamp);
 }
}
