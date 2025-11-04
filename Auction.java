package auction;

//Auction.java
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Auction {
 private static int NEXT_ID = 1;
 private final int auctionId;
 private final AuctionItem item;
 private final Seller seller;
 private final LocalDateTime start;
 private final LocalDateTime end;
 private boolean closed = false;
 private final List<Bid> bids = new ArrayList<>();
 private Winner winner = null;

 public Auction(AuctionItem item, Seller seller, LocalDateTime start, LocalDateTime end) {
     if (item == null || seller == null) throw new IllegalArgumentException("Item and seller required");
     if (start == null || end == null || end.isBefore(start)) throw new IllegalArgumentException("Invalid start/end times");
     this.auctionId = NEXT_ID++;
     this.item = item;
     this.seller = seller;
     this.start = start;
     this.end = end;
 }

 public int getAuctionId() { return auctionId; }
 public AuctionItem getItem() { return item; }
 public Seller getSeller() { return seller; }
 public LocalDateTime getStart() { return start; }
 public LocalDateTime getEnd() { return end; }
 public boolean isClosed() { return closed; }
 public List<Bid> getBids() { return new ArrayList<>(bids); } // defensive copy

 // placeBid validates the time window and bidding rules (must exceed current highest)
 public synchronized boolean placeBid(Bid bid) {
     LocalDateTime now = bid.getTimestamp();
     if (closed) {
         System.out.println("Auction #" + auctionId + " is closed. Bid rejected.");
         return false;
     }
     if (now.isBefore(start) || now.isAfter(end)) {
         System.out.println("Bid timestamp outside auction window. Valid window: " + start + " to " + end);
         return false;
     }
     double currentHighest = getCurrentHighestAmount().orElse(0.0);
     if (bid.getAmount() <= currentHighest) {
         System.out.println("Bid must exceed current highest bid (" + currentHighest + ").");
         return false;
     }

     bids.add(bid);
     System.out.println("Bid accepted. Auction #" + auctionId + " current highest: " + bid.getAmount() + " by Bidder#" + bid.getBidder().getId());
     return true;
 }

 public Optional<Double> getCurrentHighestAmount() {
     return bids.stream().map(Bid::getAmount).max(Double::compareTo);
 }

 public Optional<Bid> getHighestBid() {
     return bids.stream().max((b1, b2) -> Double.compare(b1.getAmount(), b2.getAmount()));
 }

 // close auction: determine winner per business rules
 public synchronized void closeAuction() {
     if (closed) {
         System.out.println("Auction already closed.");
         return;
     }
     closed = true;
     Optional<Bid> hb = getHighestBid();
     if (hb.isPresent()) {
         Bid winningBid = hb.get();
         // respect reserve price
         if (winningBid.getAmount() >= item.getReservePrice()) {
             winner = new Winner(this, winningBid.getBidder(), winningBid.getAmount());
             System.out.println("Auction #" + auctionId + " closed. Winner: Bidder#" + winner.getBidder().getId() + " Price: " + winner.getAmount());
         } else {
             System.out.println("Auction #" + auctionId + " closed. No winner (highest bid below reserve). Highest: " + winningBid.getAmount() + " Reserve: " + item.getReservePrice());
         }
     } else {
         System.out.println("Auction #" + auctionId + " closed with no bids.");
     }
 }

 public Winner getWinner() { return winner; }

 public void displaySummary() {
     System.out.println("Auction #" + auctionId + " - Item: " + item.getTitle());
     System.out.println(" Seller: " + seller.getName() + " | Window: " + start + " to " + end + " | Closed: " + closed);
     System.out.println(" Bids: " + bids.size());
     getHighestBid().ifPresent(b -> System.out.println("  Highest: " + b.getAmount() + " by Bidder#" + b.getBidder().getId()));
     if (winner != null) {
         System.out.println(" Winner: Bidder#" + winner.getBidder().getId() + " Amount: " + winner.getAmount() + " Settled: " + (winner.isSettled() ? "Yes" : "No"));
     }
 }
}

