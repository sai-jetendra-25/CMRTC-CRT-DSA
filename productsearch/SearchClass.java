package productsearch;
import java.util.*;
public class SearchClass {
	static Product getnewProdwithoutId(Scanner sc) {
		 System.out.println("Enter Name:");
		 String name = sc.nextLine();
		 System.out.println("Enter price:");
		 float price = Float.parseFloat(sc.nextLine());
		 System.out.println("Enter qty:");
		 int qty = Integer.parseInt(sc.nextLine());
		 
		 return new Product(name, qty,price);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Product [] prod = new Product[100];
		while(true) {
			System.out.println("1.add new product/n2.Search Product");
			switch(Integer.parseInt(sc.nextLine())) {
			case 1:
				prod[Product.getidGen()]= getnewProdwithoutId(sc);
				break;
			case 2:
				System.out.println("Enter id:");
				System.out.println(searchbyId(prod,sc.nextLine()));
			}
		}
	}
	private static String searchbyId(Product[] prod,String target) {
		for(int i=0;i<Product.getidGen();i++) {
			if(prod[i].getId().equalsIgnoreCase(target)) {
				return prod[i].toString();
			}
		}
		return "product not Available";
	}

}