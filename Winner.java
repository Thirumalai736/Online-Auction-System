package auction;

//Winner.java
public class Winner {
 private final Auction auction;
 private final Bidder bidder;
 private final double amount;
 private boolean confirmed = false;
 private boolean settled = false;

 public Winner(Auction auction, Bidder bidder, double amount) {
     this.auction = auction;
     this.bidder = bidder;
     this.amount = amount;
 }

 public Auction getAuction() { return auction; }
 public Bidder getBidder() { return bidder; }
 public double getAmount() { return amount; }

 public boolean isConfirmed() { return confirmed; }
 public void confirm() { this.confirmed = true; }

 public boolean isSettled() { return settled; }
 public void setSettled(boolean settled) { this.settled = settled; }
}

