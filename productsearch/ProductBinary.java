package productsearch;
import java.util.*;

public class ProductBinary {
    static Product getnewProdwithoutId(Scanner sc) {
        System.out.println("Enter Name:");
        String name = sc.nextLine();
        System.out.println("Enter price:");
        float price = Float.parseFloat(sc.nextLine());
        System.out.println("Enter qty:");
        int qty = Integer.parseInt(sc.nextLine());
        return new Product(name, qty, price);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] prod = new Product[100];
        while (true) {
            System.out.println("1. Add new product");
            System.out.println("2. Search Product");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    prod[Product.getidGen()] =
                            getnewProdwithoutId(sc);
                    break;

                case 2:
                    System.out.println("Enter id:");
                    System.out.println(searchbyId(prod, sc.nextLine()));
                    break;
            }
        }
    }
    private static String searchbyId(Product[] prod, String target) {
        int low = 0;
        int high = Product.getidGen() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = prod[mid].getId().compareToIgnoreCase(target);
            if (cmp == 0) {
                return prod[mid].toString();
            }
            else if (cmp > 0) {
                high = mid-1;
            }
            else {
                low = mid+1;
            }
        }
        return "product not Available";
    }
}