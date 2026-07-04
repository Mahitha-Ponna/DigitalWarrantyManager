package application;

import java.util.Scanner;

import dataaccess.UserDAO;
import models.Product;
import dataaccess.ProductDAO;
import java.time.LocalDate;
import database.DatabaseConnection;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();

        System.out.println("================================");
        System.out.println(" DIGITAL WARRANTY MANAGER ");
        System.out.println("================================");

        System.out.print("Username : ");
        String username = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine();

        boolean status = userDAO.login(username, password);

        if (status) {
          System.out.println("\nLogin Successful!");
          while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Dashboard");
            System.out.println("7. Expired Warranty");
            System.out.println("8. Exit");

            System.out.print("Enter Choice : ");

            int choice = Integer.parseInt(sc.nextLine());
            if(choice == 1)
            {

                Product product = new Product();

                product.setUserId(1);

                System.out.print("Enter Product Name : ");
                product.setProductName(sc.nextLine());

                System.out.print("Enter Brand : ");
                product.setBrand(sc.nextLine());

                System.out.print("Enter Category : ");
                product.setCategory(sc.nextLine());

                System.out.print("Enter Purchase Date (yyyy-mm-dd) : ");
                LocalDate purchaseDate = LocalDate.parse(sc.nextLine());

                product.setPurchaseDate(purchaseDate);

                System.out.print("Enter Warranty Months : ");
                int months = Integer.parseInt(sc.nextLine());

                product.setWarrantyMonths(months);

                product.setExpiryDate(purchaseDate.plusMonths(months));

                System.out.print("Enter Seller Name : ");
                product.setSeller(sc.nextLine());

                System.out.print("Enter Price : ");
                product.setPrice(Double.parseDouble(sc.nextLine()));

                ProductDAO dao = new ProductDAO();

                boolean productAdded = dao.addProduct(product);

                if(productAdded)
                {
                    System.out.println("\nProduct Added Successfully.");
                }
                else
                {
                    System.out.println("\nFailed to Add Product.");
                }

            }
            if (choice == 2) {

                ProductDAO dao = new ProductDAO();

                dao.viewProducts();

            }
            if(choice == 3)
            {

                System.out.print("Enter Product Name : ");

                String productName = sc.nextLine();

                ProductDAO dao = new ProductDAO();

                dao.searchProduct(productName);

            }
            if(choice == 4)
            {

                System.out.print("Enter Product ID : ");
                int productId = Integer.parseInt(sc.nextLine());

                System.out.print("Enter New Seller : ");
                String seller = sc.nextLine();

                System.out.print("Enter New Price : ");
                double price = Double.parseDouble(sc.nextLine());

                ProductDAO dao = new ProductDAO();

                boolean updated = dao.updateProduct(productId, seller, price);

                if(updated)
                {
                    System.out.println("Product Updated Successfully.");
                }
                else
                {
                    System.out.println("Product Not Found.");
                }

            }
            if(choice == 5)
            {

                System.out.print("Enter Product ID : ");
                int productId = Integer.parseInt(sc.nextLine());

                System.out.print("Are you sure you want to delete? (Y/N) : ");
                String confirm = sc.nextLine();

                if(confirm.equalsIgnoreCase("Y"))
                {

                    ProductDAO dao = new ProductDAO();

                    boolean deleted = dao.deleteProduct(productId);

                    if(deleted)
                    {
                        System.out.println("Product Deleted Successfully.");
                    }
                    else
                    {
                        System.out.println("Product Not Found.");
                    }

                }
                else
                {
                    System.out.println("Delete Cancelled.");
                }

            }
            if(choice == 6)
            {

                ProductDAO dao = new ProductDAO();

                dao.dashboard();

            }
            if(choice == 7)
            {

                ProductDAO dao = new ProductDAO();

                dao.expiredWarranty();

            }
            if(choice == 8)
            {
            	System.out.println();
            	System.out.println("======================================");
            	System.out.println(" Visit Again!");
            	System.out.println("======================================");
            	
                System.out.println("Thank You for Using Digital Warranty Manager.");

                System.exit(0);

            }
            if(choice < 1 || choice > 8)
            {
                System.out.println("\nInvalid Choice! Please Enter Between 1 and 8.");
            }
          }

        } else {

            System.out.println("\nInvalid Username or Password!");

        }

        sc.close();

    }

}