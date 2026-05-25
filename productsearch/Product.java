package productsearch;

public class Product {
	private static int idGen;
	private String name,id;
	private int qty;
	private float price;
	
	static {
		idGen=0;
	}{
		idGen++;
	}
	public static int getidGen() {
		return idGen;
	}
	public Product(String Name,int qty,float price) {
		Name = name;
		this.id=id;
		this.qty=qty;
		this.price=price;
		
	}
	
	public Product(String Name,String id,int qty,float price) {
		Name = name;
		this.id=id;
		this.qty=qty;
		this.price=price;
	}
	public String getname() {
		return name;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	}

    public String toString() {
		return "Product [Name="+name+",id="+id+",qty="+qty+",price="+price+"]";
	}
}



