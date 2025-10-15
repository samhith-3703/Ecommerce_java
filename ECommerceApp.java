import java.util.Scanner;

class product{
    int productId;
    String productName;
    double productPrice;
    int productStock;

     //Constructor
    product(int id, String name, double price, int stock) {
        this.productId = id;
        this.productName = name;
        this.productPrice = price;
        this.productStock = stock;
    

}

public boolean buyProduct(int quantity){
    if(quantity <= productStock){
       productStock -= quantity;
        return true;
    }
    else{
        System.out.println("Not enough stock for"+ productName);
        return false;
    }
}
public void displayProduct(){
   System.out.println(productId + " |" + productName +"|" + " ₹" + productPrice + "| stock:" + productStock );

    }
}

//Main class
public class ECommerceApp{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        product p1 = new product(1001,"Laptop",5000,5);
        product p2 = new product(1002,"Mouse",2000,10);
        product p3 = new product(1003,"Smartphone",25000,8);

        product[] products ={p1,p2,p3};

        System.out.println("Available Products");
        for(product p : products){
            p.displayProduct();
        }
        System.out.println("\nEnter the coustomer name:");
        String cname = sc.nextLine();

        double bill = 0;

        System.out.println("\nHow many products want to buy?");
        int n =sc.nextInt();

        for (int i=0;i<n;i++){
            System.out.println("\nEnter Product ID:");
            int pid =sc.nextInt();
            System.out.println("Enter the Quantity:");
            int qty =sc.nextInt();

             for (product p : products) {
                if (p.productId == pid) {
                    boolean success = p.buyProduct(qty);
                    if (success) {
                        bill += p.productPrice * qty;
                        System.out.println("✅ " + p.productName + " added to cart.");
                    }
                }
            }
        }

        System.out.println("\n Purchase Summary");
        System.out.println("Customer Name: " + cname);
        System.out.println("Total Bill: ₹" + bill);

        System.out.println("\nUpdated Product Stock");
        for (product p : products) {
            p.displayProduct();
        }

        sc.close();
    }
}
        