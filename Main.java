package auction;

//Main.java (entry point, menu-driven)
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
 private static final AuctionHouse house = new AuctionHouse();
 private static final Scanner scanner = new Scanner(System.in);
 private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

 public static void main(String[] args) {
     System.out.println("Welcome to the Online Auction Console App");
     boolean exit = false;
     while (!exit) {
         printMenu();
         String choice = scanner.nextLine().trim();
         try {
             switch (choice) {
                 case "1": addSeller(); break;
                 case "2": addItem(); break;
                 case "3": createAuction(); break;
                 case "4": registerBidder(); break;
                 case "5": placeBid(); break;
                 case "6": closeAuction(); break;
                 case "7": settlePayment(); break;
                 case "8": house.showAuctions(); break;
                 case "9": exit = true; break;
                 default: System.out.println("Invalid option. Try again.");
             }
         } catch (Exception ex) {
             System.out.println("Error: " + ex.getMessage());
         }
         System.out.println();
     }
     System.out.println("Goodbye!");
 }

 private static void printMenu() {
     System.out.println("Menu:");
     System.out.println("1. Add Seller");
     System.out.println("2. Add Item");
     System.out.println("3. Create Auction");
     System.out.println("4. Register Bidder");
     System.out.println("5. Place Bid");
     System.out.println("6. Close Auction");
     System.out.println("7. Settle Payment");
     System.out.println("8. Display Auctions");
     System.out.println("9. Exit");
     System.out.print("Choose: ");
 }

 private static void addSeller() {
     System.out.print("Seller name: ");
     String name = scanner.nextLine();
     System.out.print("Seller email: ");
     String email = scanner.nextLine();
     Seller s = house.addSeller(name, email);
     System.out.println("Added seller #" + s.getId());
 }

 private static void addItem() {
     System.out.print("Item title: ");
     String title = scanner.nextLine();
     System.out.print("Item description: ");
     String desc = scanner.nextLine();
     double reserve = -1;
     while (reserve < 0) {
         System.out.print("Reserve price (>=0): ");
         try {
             reserve = Double.parseDouble(scanner.nextLine().trim());
             if (reserve < 0) System.out.println("Reserve must be >= 0");
         } catch (NumberFormatException nfe) {
             System.out.println("Invalid number.");
         }
     }
     AuctionItem it = house.addItem(title, desc, reserve);
     System.out.println("Added item #" + it.getItemId());
 }

 private static void createAuction() {
     System.out.print("Item ID to auction: ");
     int itemId = Integer.parseInt(scanner.nextLine().trim());
     System.out.print("Seller ID: ");
     int sellerId = Integer.parseInt(scanner.nextLine().trim());
     AuctionItem item = house.findItem(itemId).orElse(null);
     Seller seller = house.findSeller(sellerId).orElse(null);
     if (item == null) { System.out.println("Item not found."); return; }
     if (seller == null) { System.out.println("Seller not found."); return; }
     System.out.print("Start datetime (yyyy-MM-dd HH:mm): ");
     LocalDateTime start = LocalDateTime.parse(scanner.nextLine().trim(), dtf);
     System.out.print("End datetime (yyyy-MM-dd HH:mm): ");
     LocalDateTime end = LocalDateTime.parse(scanner.nextLine().trim(), dtf);
     Auction a = house.createAuction(item, seller, start, end);
     System.out.println("Created Auction #" + a.getAuctionId());
 }

 private static void registerBidder() {
     System.out.print("Bidder name: ");
     String name = scanner.nextLine();
     System.out.print("Bidder email: ");
     String email = scanner.nextLine();
     Bidder b = house.addBidder(name, email);
     System.out.println("Registered Bidder #" + b.getId());
 }

 private static void placeBid() {
     System.out.print("Auction ID: ");
     int aid = Integer.parseInt(scanner.nextLine().trim());
     System.out.print("Bidder ID: ");
     int bidid = Integer.parseInt(scanner.nextLine().trim());
     System.out.print("Amount: ");
     double amount = Double.parseDouble(scanner.nextLine().trim());
     // Use current time for bid time
     LocalDateTime now = LocalDateTime.now();
     boolean ok = house.placeBid(aid, bidid, amount, now);
     if (ok) {
         System.out.println("Bid placed successfully.");
     } else {
         System.out.println("Bid failed.");
     }
 }

 private static void closeAuction() {
     System.out.print("Auction ID to close: ");
     int aid = Integer.parseInt(scanner.nextLine().trim());
     house.closeAuction(aid);
     // if there's a winner, ask to confirm
     Auction a = house.findAuction(aid).orElse(null);
     if (a != null && a.getWinner() != null) {
         System.out.print("Confirm winner now? (y/n): ");
         String c = scanner.nextLine().trim().toLowerCase();
         if (c.equals("y")) {
             house.confirmWinner(aid);
         } else {
             System.out.println("Winner not confirmed yet.");
         }
     }
 }

 private static void settlePayment() {
     System.out.print("Auction ID to settle: ");
     int aid = Integer.parseInt(scanner.nextLine().trim());
     Auction a = house.findAuction(aid).orElse(null);
     if (a == null) { System.out.println("Auction not found."); return; }
     Winner w = a.getWinner();
     if (w == null) { System.out.println("No winner for this auction."); return; }
     if (!w.isConfirmed()) {
         System.out.println("Winner not confirmed. Confirm now? (y/n): ");
         String c = scanner.nextLine().trim().toLowerCase();
         if (c.equals("y")) {
             house.confirmWinner(aid);
         } else {
             System.out.println("Cannot settle without confirmation.");
             return;
         }
     }
     System.out.print("Payment reference (e.g. TXN123): ");
     String payRef = scanner.nextLine().trim();
     try {
         Settlement s = house.settlePayment(aid, payRef);
         s.printReceipt();
     } catch (Exception ex) {
         System.out.println("Settlement failed: " + ex.getMessage());
     }
 }
}

