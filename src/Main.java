import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TransactionDAO dao = new TransactionDAO();

        try (Connection conn = DBConnection.getConnection()) {
            setupTable(conn);
            System.out.println("==========================================");
            System.out.println("   FINANCIAL DATA & ANALYTICS SYSTEM      ");
            System.out.println("==========================================");

            while (true) {
                System.out.println("\n[1] Add [2] View All [3] Search (Universal) [4] Trends");
                System.out.println("[5] Delete [6] Exit [7] Export CSV Report");
                System.out.print("Action > ");
                
                String input = sc.nextLine();
                int choice;
                try { choice = Integer.parseInt(input); } catch (Exception e) { continue; }

                if (choice == 6) break;

                switch (choice) {
                    case 1:
                        System.out.print("Desc: "); String d = sc.nextLine();
                        System.out.print("Amount: "); double a = Double.parseDouble(sc.nextLine());
                        System.out.print("Category: "); String c = sc.nextLine();
                        dao.saveTransaction(new Transaction(d, a, c));
                        break;
                    case 2:
                        displayHistory("ALL TRANSACTIONS", dao.getAllTransactions());
                        break;
                    case 3:
                        System.out.print("Search Keyword: ");
                        displayHistory("SEARCH RESULTS", dao.searchByKeyword(sc.nextLine()));
                        break;
                    case 4:
                        dao.displayFinancialTrends();
                        break;
                    case 5:
                        System.out.print("Description to delete: ");
                        dao.deleteByDescription(sc.nextLine());
                        break;
                    case 7:
                        dao.generateCSVReport();
                        break;
                }
            }
        } catch (Exception e) {
            System.err.println("Critical Error: " + e.getMessage());
        } finally {
            System.out.println("System Offline.");
            sc.close();
        }
    }

    private static void displayHistory(String title, List<Transaction> history) {
        System.out.println("\n--- " + title + " ---");
        System.out.printf("%-20s | %-10s | %-15s%n", "Description", "Amount", "Category");
        double total = 0;
        for (Transaction t : history) {
            System.out.printf("%-20s | %-10.2f | %-15s%n", t.getDescription(), t.getAmount(), t.getCategory());
            total += t.getAmount();
        }
        System.out.println("TOTAL: Rs. " + total);
    }

    private static void setupTable(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS transactions (id INT AUTO_INCREMENT PRIMARY KEY, description VARCHAR(255), amount DECIMAL(10,2), category VARCHAR(100))";
        try (Statement stmt = conn.createStatement()) { stmt.execute(sql); }
    }
}