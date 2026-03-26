package FoodOrderingSystem;

import java.sql.*;

public class OrderDAO {
	 public void placeOrder(int itemId, int qty) throws Exception {
	        Connection con = DBConnection.getConnection();

	        PreparedStatement ps1 = con.prepareStatement(
	            "SELECT price FROM menu WHERE id=?");
	        ps1.setInt(1, itemId);

	        ResultSet rs = ps1.executeQuery();

	        if(rs.next()) {
	            double price = rs.getDouble(1);
	            double total = price * qty;

	            PreparedStatement ps2 = con.prepareStatement(
	                "INSERT INTO orders(item_id, quantity, total_price) VALUES (?, ?, ?)");

	            ps2.setInt(1, itemId);
	            ps2.setInt(2, qty);
	            ps2.setDouble(3, total);

	            ps2.executeUpdate();

	            System.out.println("Order placed!");
	        } else {
	            System.out.println("Invalid item!");
	        }

	        con.close();
	    }

	    // READ ORDERS (BILL)
	    public void generateBill() throws Exception {
	        Connection con = DBConnection.getConnection();
	        Statement st = con.createStatement();

	        ResultSet rs = st.executeQuery(
	            "SELECT m.name, o.quantity, o.total_price " +
	            "FROM orders o JOIN menu m ON o.item_id = m.id");

	        double grandTotal = 0;

	        System.out.println("\n---- BILL ----");

	        while(rs.next()) {
	            String name = rs.getString(1);
	            int qty = rs.getInt(2);
	            double total = rs.getDouble(3);

	            grandTotal += total;
	            System.out.println(name + " x" + qty + " = ₹" + total);
	        }

	        System.out.println("Total = ₹" + grandTotal);
	        con.close();
	    }

	    // UPDATE ORDER
	    public void updateOrder(int orderId, int qty) throws Exception {
	        Connection con = DBConnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(
	            "UPDATE orders SET quantity=? WHERE order_id=?");

	        ps.setInt(1, qty);
	        ps.setInt(2, orderId);

	        int rows = ps.executeUpdate();

	        if(rows > 0)
	            System.out.println("Order updated!");
	        else
	            System.out.println("Order not found!");

	        con.close();
	    }

	    // DELETE ORDER
	    public void deleteOrder(int orderId) throws Exception {
	        Connection con = DBConnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(
	            "DELETE FROM orders WHERE order_id=?");

	        ps.setInt(1, orderId);

	        int rows = ps.executeUpdate();

	        if(rows > 0)
	            System.out.println("Order deleted!");
	        else
	            System.out.println("Order not found!");

	        con.close();
	    }

}
