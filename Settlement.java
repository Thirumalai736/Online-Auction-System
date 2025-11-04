package auction;

//Settlement.java
import java.time.LocalDateTime;

public class Settlement {
 private static int NEXT_ID = 1;
 private final int settlementId;
 private final Winner winner;
 private final LocalDateTime settledAt;
 private final String paymentReference;

 public Settlement(Winner winner, String paymentReference) {
     if (winner == null) throw new IllegalArgumentException("Winner required");
     if (!winner.isConfirmed()) throw new IllegalStateException("Winner must be confirmed before settlement");
     this.settlementId = NEXT_ID++;
     this.winner = winner;
     this.paymentReference = (paymentReference == null ? "N/A" : paymentReference);
     this.settledAt = LocalDateTime.now();
     winner.setSettled(true);
 }

 public int getSettlementId() { return settlementId; }
 public Winner getWinner() { return winner; }
 public LocalDateTime getSettledAt() { return settledAt; }
 public String getPaymentReference() { return paymentReference; }

 public void printReceipt() {
     System.out.println("---------- Settlement Receipt ----------");
     System.out.println("Settlement ID: " + settlementId);
     System.out.println("Auction ID: " + winner.getAuction().getAuctionId());
     System.out.println("Item: " + winner.getAuction().getItem().getTitle());
     System.out.println("Seller: " + winner.getAuction().getSeller().getName());
     System.out.println("Buyer: " + winner.getBidder().getName() + " (Bidder#" + winner.getBidder().getId() + ")");
     System.out.println("Amount Paid: " + winner.getAmount());
     System.out.println("Payment Ref: " + paymentReference);
     System.out.println("Settled At: " + settledAt);
     System.out.println("Item transfer status: TRANSFERRED to buyer.");
     System.out.println("----------------------------------------");
 }
}

