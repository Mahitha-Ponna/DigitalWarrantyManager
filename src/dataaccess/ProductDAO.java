package dataaccess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DatabaseConnection;
import models.Product;
import java.time.LocalDate;

public class ProductDAO {

    // Add Product
    public boolean addProduct(Product product) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "INSERT INTO products(user_id,product_name,brand,category,purchase_date,warranty_months,expiry_date,seller,price) VALUES(?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, product.getUserId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getBrand());
            ps.setString(4, product.getCategory());
            ps.setDate(5, java.sql.Date.valueOf(product.getPurchaseDate()));
            ps.setInt(6, product.getWarrantyMonths());
            ps.setDate(7, java.sql.Date.valueOf(product.getExpiryDate()));
            ps.setString(8, product.getSeller());
            ps.setDouble(9, product.getPrice());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View Products
    public void viewProducts() {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n=================================================================================================");
            System.out.printf("%-5s %-25s %-15s %-20s %-12s %-10s%n",
                    "ID", "Product", "Brand", "Category", "Expiry", "Status");
            System.out.println("=================================================================================================");

            while (rs.next()) {

                LocalDate expiryDate = rs.getDate("expiry_date").toLocalDate();

                String status;

                if (expiryDate.isBefore(LocalDate.now())) {
                    status = "EXPIRED";
                } else {
                    status = "ACTIVE";
                }

                System.out.printf("%-5d %-25s %-15s %-20s %-12s %-10s%n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("brand"),
                        rs.getString("category"),
                        expiryDate,
                        status);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
 // Search Product
    public void searchProduct(String productName) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM products WHERE product_name LIKE ? OR brand LIKE ? OR category LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + productName + "%");
            ps.setString(2, "%" + productName + "%");
            ps.setString(3, "%" + productName + "%");

            ResultSet rs = ps.executeQuery();

            System.out.println("\n=========== SEARCH RESULT ===========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID      : " + rs.getInt("product_id"));
                System.out.println("Product Name    : " + rs.getString("product_name"));
                System.out.println("Brand           : " + rs.getString("brand"));
                System.out.println("Category        : " + rs.getString("category"));
                System.out.println("Purchase Date   : " + rs.getDate("purchase_date"));
                System.out.println("Warranty Months : " + rs.getInt("warranty_months"));
                System.out.println("Expiry Date     : " + rs.getDate("expiry_date"));
                System.out.println("Seller          : " + rs.getString("seller"));
                System.out.println("Price           : " + rs.getDouble("price"));
                System.out.println("--------------------------------------");
            }

            if (!found) {
                System.out.println("No Product Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
 // Update Product
    public boolean updateProduct(int productId, String seller, double price) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "UPDATE products SET seller=?, price=? WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, seller);
            ps.setDouble(2, price);
            ps.setInt(3, productId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
 // Delete Product
    public boolean deleteProduct(int productId) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "DELETE FROM products WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
 // Dashboard
    public void dashboard() {
    	System.out.println("\n======================================");
    	System.out.println("          WARRANTY DASHBOARD");
    	System.out.println("======================================");

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql1 = "SELECT COUNT(*) FROM products";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                System.out.println("\n========== DASHBOARD ==========");
                System.out.println("Total Products : " + rs1.getInt(1));
            }

            String sql2 = "SELECT COUNT(*) FROM products WHERE expiry_date >= CURDATE()";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                System.out.println("Active Warranties : " + rs2.getInt(1));
            }

            String sql3 = "SELECT COUNT(*) FROM products WHERE expiry_date < CURDATE()";
            PreparedStatement ps3 = con.prepareStatement(sql3);
            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                System.out.println("Expired Warranties : " + rs3.getInt(1));
            }

            String sql4 = "SELECT COUNT(*) FROM products WHERE expiry_date BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 30 DAY)";
            PreparedStatement ps4 = con.prepareStatement(sql4);
            ResultSet rs4 = ps4.executeQuery();

            if (rs4.next()) {
                System.out.println("Expiring Within 30 Days : " + rs4.getInt(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
 // Expired Warranty
    public void expiredWarranty() {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM products WHERE expiry_date < CURDATE()";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n======= EXPIRED PRODUCTS =======");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID : " + rs.getInt("product_id"));
                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Brand : " + rs.getString("brand"));
                System.out.println("Expiry Date : " + rs.getDate("expiry_date"));
                System.out.println("-----------------------------");

            }

            if(!found)
            {
                System.out.println("No Expired Products Found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}