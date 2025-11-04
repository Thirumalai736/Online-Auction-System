package auction;

//AuctionHouse.java
import java.time.LocalDateTime;
import java.util.*;

public class AuctionHouse {
 private final Map<Integer, Seller> sellers = new HashMap<>();
 private final Map<Integer, Bidder> bidders = new HashMap<>();
 private final Map<Integer, AuctionItem> items = new HashMap<>();
 private final Map<Integer, Auction> auctions = new HashMap<>();
 private final List<Settlement> settlements = new ArrayList<>();

 // Sellers
 public Seller addSeller(String name, String email) {
     Seller s = new Seller(name, email);
     sellers.put(s.getId(), s);
     return s;
 }
 public Optional<Seller> findSeller(int id) { return Optional.ofNullable(sellers.get(id)); }

 // Bidders
 public Bidder addBidder(String name, String email) {
     Bidder b = new Bidder(name, email);
     bidders.put(b.getId(), b);
     return b;
 }
 public Optional<Bidder> findBidder(int id) { return Optional.ofNullable(bidders.get(id)); }

 // Items
 public AuctionItem addItem(String title, String desc, double reserve) {
     AuctionItem it = new AuctionItem(title, desc, reserve);
     items.put(it.getItemId(), it);
     return it;
 }
 public Optional<AuctionItem> findItem(int id) { return Optional.ofNullable(items.get(id)); }

 // Auctions
 public Auction createAuction(AuctionItem item, Seller seller, LocalDateTime start, LocalDateTime end) {
     Auction a = new Auction(item, seller, start, end);
     auctions.put(a.getAuctionId(), a);
     return a;
 }
 public Optional<Auction> findAuction(int id) { return Optional.ofNullable(auctions.get(id)); }

 public Collection<Auction> getAllAuctions() { return auctions.values(); }

 public boolean placeBid(int auctionId, int bidderId, double amount, LocalDateTime when) {
     Auction a = auctions.get(auctionId);
     Bidder b = bidders.get(bidderId);
     if (a == null) {
         System.out.println("Auction not found.");
         return false;
     }
     if (b == null) {
         System.out.println("Bidder not found.");
         return false;
     }
     Bid newBid = new Bid(a, b, amount, when);
     return a.placeBid(newBid);
 }

 public void closeAuction(int auctionId) {
     Auction a = auctions.get(auctionId);
     if (a == null) {
         System.out.println("Auction not found.");
         return;
     }
     a.closeAuction();
 }

 public Settlement settlePayment(int auctionId, String paymentRef) {
     Auction a = auctions.get(auctionId);
     if (a == null) throw new IllegalArgumentException("Auction not found");
     Winner w = a.getWinner();
     if (w == null) throw new IllegalStateException("No winner to settle");
     if (!w.isConfirmed()) throw new IllegalStateException("Winner not confirmed");
     if (w.isSettled()) throw new IllegalStateException("Already settled");

     Settlement s = new Settlement(w, paymentRef);
     settlements.add(s);
     return s;
 }

 public void confirmWinner(int auctionId) {
     Auction a = auctions.get(auctionId);
     if (a == null) {
         System.out.println("Auction not found");
         return;
     }
     Winner w = a.getWinner();
     if (w == null) {
         System.out.println("No winner for this auction");
         return;
     }
     w.confirm();
     System.out.println("Winner confirmed: Bidder#" + w.getBidder().getId());
 }

 public void showAuctions() {
     if (auctions.isEmpty()) {
         System.out.println("No auctions available.");
         return;
     }
     for (Auction a : auctions.values()) {
         a.displaySummary();
         System.out.println();
     }
 }
}

