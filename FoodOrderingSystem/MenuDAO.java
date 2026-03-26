package FoodOrderingSystem;
import java.sql.*;

public class MenuDAO {
	// CREATE (Add item)
    public void addItem(String name, double price) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO menu(name, price) VALUES (?, ?)");
        
        ps.setString(1, name);
        ps.setDouble(2, price);
        ps.executeUpdate();

        System.out.println("Item added!");
        con.close();
    }

    // READ (View menu)
    public void viewMenu() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM menu");

        System.out.println("\n---- MENU ----");
        while(rs.next()) {
            System.out.println(rs.getInt("id") + " "
                    + rs.getString("name") + " ₹"
                    + rs.getDouble("price"));
        }
        con.close();
    }

    // UPDATE
    public void updateItem(int id, double newPrice) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE menu SET price=? WHERE id=?");

        ps.setDouble(1, newPrice);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if(rows > 0)
            System.out.println("Item updated!");
        else
            System.out.println("Item not found!");

        con.close();
    }

    // DELETE
    public void deleteItem(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM menu WHERE id=?");

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if(rows > 0)
            System.out.println("Item deleted!");
        else
            System.out.println("Item not found!");

        con.close();
    }
}
