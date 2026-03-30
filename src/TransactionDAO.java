import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

public class TransactionDAO {

    // 1. Save Transaction
    public void saveTransaction(Transaction t) {
        String sql = "INSERT INTO transactions (description, amount, category) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, t.getDescription());
            pstmt.setDouble(2, t.getAmount());
            pstmt.setString(3, t.getCategory());
            pstmt.executeUpdate();
            System.out.println(">> Success: Transaction Recorded.");
        } catch (SQLException e) {
            System.err.println("Database Error (Save): " + e.getMessage());
        }
    }

    // 2. Fetch All
    public List<Transaction> getAllTransactions() {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY id DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Transaction(rs.getString("description"), rs.getDouble("amount"), rs.getString("category")));
            }
        } catch (SQLException e) {
            System.err.println("Database Error (Fetch): " + e.getMessage());
        }
        return list;
    }

    // 3. Universal Search
    public List<Transaction> searchByKeyword(String keyword) {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE description LIKE ? OR category LIKE ? OR CAST(amount AS CHAR) LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String fuzzy = "%" + keyword + "%";
            pstmt.setString(1, fuzzy);
            pstmt.setString(2, fuzzy);
            pstmt.setString(3, fuzzy);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new Transaction(rs.getString("description"), rs.getDouble("amount"), rs.getString("category")));
            }
        } catch (SQLException e) {
            System.err.println("Search Error: " + e.getMessage());
        }
        return list;
    }

    // 4. Advanced Analytics (Trends)
    public void displayFinancialTrends() {
        String sql = "SELECT category, SUM(amount) as total, COUNT(*) as count FROM transactions GROUP BY category";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- CATEGORY WISE ANALYTICS ---");
            System.out.printf("%-15s | %-10s | %-10s%n", "Category", "Count", "Total Sum");
            System.out.println("------------------------------------------");
            while (rs.next()) {
                System.out.printf("%-15s | %-10d | Rs. %-10.2f%n", 
                    rs.getString("category"), rs.getInt("count"), rs.getDouble("total"));
            }
        } catch (SQLException e) {
            System.err.println("Analytics Error: " + e.getMessage());
        }
    }

    // 5. NEW: CSV Report Generation (Professional Feature)
    public void generateCSVReport() {
        String sql = "SELECT * FROM transactions";
        String filename = "finance_report.csv";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql);
             FileWriter writer = new FileWriter(filename)) {

            writer.append("Description,Amount,Category\n");
            while (rs.next()) {
                writer.append(rs.getString("description")).append(",");
                writer.append(String.valueOf(rs.getDouble("amount"))).append(",");
                writer.append(rs.getString("category")).append("\n");
            }
            System.out.println(">> Success: Report generated as '" + filename + "'.");

            // Automatically open the file in Excel (Windows OS)
            Runtime.getRuntime().exec("cmd /c start " + filename);

        } catch (SQLException | IOException e) {
            System.err.println("Report Generation Error: " + e.getMessage());
        }
    }

    // 6. Delete
    public void deleteByDescription(String description) {
        String sql = "DELETE FROM transactions WHERE description = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, description);
            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? ">> Success: Deleted." : ">> Error: Not Found.");
        } catch (SQLException e) {
            System.err.println("Delete Error: " + e.getMessage());
        }
    }
}