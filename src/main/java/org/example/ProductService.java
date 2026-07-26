package org.example;

import javax.swing.text.View;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductService {
    static ArrayList<Product> product=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);

    public static void main(String[] args) {
        while (true){
            System.out.println("-----------------------------------------------");
            System.out.println("1. Add Product\n2. View All Products\n3. Search Product\n4. Update Product\n5. Update Product Price" +
                    "\n6. Update Product Stock\n7. Delete Product\n8. Exit");
            System.out.println("----------------------------------------------");
            System.out.print("Enter Your Choice: ");
            int ch=sc.nextInt();
            if (ch>=1&&ch<=8){
                switch (ch){
                    case 1:
                        addProduct();
                        break;
                    case 2:
                        viewAllProducts();
                        break;
                    case 3:
                        searchProduct();
                        break;
                    case 4:
                        updateProduct();
                        break;
                    case 5:
                        updateProductPrice();
                        break;
                    case 6:
                        updateProductStock();
                        break;
                    case 7:
                        deleteProduct();
                        break;
                    case 8:
                        System.out.println("Exting!!!");
                        return;

                }
            }
        }
    }
   public static void addProduct(){
       System.out.print("Enter  Product Id: ");
       int proId=sc.nextInt();
       sc.nextLine();
       System.out.print("Enter Product Name: ");
       String proName=sc.nextLine();
       System.out.print("Enter Product Category Brand: ");
       String catBrand=sc.nextLine();

       System.out.print("Enter Product Price: ");
       double proPrice=sc.nextDouble();
       sc.nextLine();
       System.out.print("Enter Stock Quantity: ");
       int quantity=sc.nextInt();
       sc.nextLine();
       System.out.print("Enter Supplier Name :");
       String supName=sc.nextLine();
       Product pro=new Product(proId,proName,catBrand,proPrice,quantity,supName);
       product.add(pro);
       System.out.println(pro);
       System.out.println("Successfully Added!!");
   }
    public static void viewAllProducts(){
        System.out.println();
        boolean found=false;
        for (Product pro : product){
            System.out.println(pro);
            found=true;
        }
        if (!found) System.out.println("No Products!!");

    }
    public static void searchProduct(){
        boolean found=false;
        System.out.print("Enter Product Id: ");
        int proId=sc.nextInt();
        for (Product pro:product){
            if (pro.getProductId()==proId){
                System.out.println(pro);
                found=true;
            }
        }if (!found) System.out.println("Product Not Found!!");
    }
    public static void updateProduct(){
        boolean found=false;
        System.out.println("Plase cilck product id you update: ");
        int proId=sc.nextInt();
        for (Product pro:product){
            if (pro.getProductId()==proId){
        while (true){
            System.out.println("---------------------------------------");
            System.out.println("1.Product Id\n2.Product Name\n3.category Brand\n4.Supplier Name\n5.Exit");
            System.out.print("Choose One: ");
            int ch=sc.nextInt();
            if (ch>=1&&ch<=5){
                switch (ch){
                    case 1:
                        System.out.print("Enter the Update Product Id: ");
                        pro.setProductId(sc.nextInt());
                        break;
                    case 2:
                        System.out.print("Enter the Update Product Name: ");
                        pro.setProductName(sc.nextLine());
                        break;
                    case 3:
                        System.out.print("Enter the Update Category Brand: ");
                        pro.setCategoryBrand(sc.nextLine());
                        break;
                    case 4:
                        System.out.print("Enter the Update Supplier Name: ");
                        pro.setSupplierName(sc.nextLine());
                        break;
                    case 5:
                        return;
                }
                System.out.println("Update Successfully!!!!");
            }
        }
    }
    }if (!found) System.out.println("Product Not Found!!!");
    }
    public static void updateProductPrice(){
        boolean found=false;
        System.out.print("Plase cilck product id you update: ");
        int proId=sc.nextInt();
        for (Product pro:product){
            if (pro.getProductId()==proId){
                System.out.print("Enter the Update Price: ");
                pro.setPrice(sc.nextDouble());
                System.out.println("Update Successfully!!");
                found=true;
            }
        }
        if (!found) System.out.println("Product Not Found!!!");

    }
    public static void updateProductStock(){
        boolean found=false;
        System.out.print("Plase cilck product id you update: ");
        int proId=sc.nextInt();
        for (Product pro:product){
            if (pro.getProductId()==proId){
                System.out.print("Enter the Update Quantity: ");
                pro.setStockQuantity(sc.nextInt());
                System.out.println("Update Successfully!!");
                found=true;
            }
        }
        if (!found) System.out.println("Product Not Found!!!");

    }
    public static void deleteProduct(){
        boolean found=false;
        System.out.print("Plase cilck product id you update: ");
        int proId=sc.nextInt();
        for (int i=0;i<product.size();i++){
            if (product.get(i).getProductId()==proId){
                product.remove(i);
                System.out.println("Detele Successfully!!");
                found=true;
            }
        }
        if (!found) System.out.println("Product Not Found!!!");

    }
}
