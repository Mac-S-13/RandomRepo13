public class Product{
	private double price;
	private boolean isOnSale;
	private String productname;

	public Product(){
		productname = new Stirng("Display Item");
		isOnSale = false;
		price = 1;
	}

	public Product(String name, double pricetoadd, boolean sale){
		productname = name;
		isOnSale = sale;
		price = pricetoadd;
	}

	public displayInfo(){
		System.out.println("Product Name:" + productname);
		System.out.println("Price:" + price);
		System.out.println("On Sale:" + isOnSale);
	}

	public double calculateDiscount(int discount){
		if(isOnSale){
			double truediscount = 1-((double)discount/100);
			double discountedvalue = price*truediscount;
			return calculateDiscount;
		}else{
			return price;
		}
	}
}

public static void main(String args[]){
	Product Laptop = new Product("Laptop", 1000, true);
	Product MissingItem = new Product();

	Laptop.displayInfo();
	MissingItem.displayInfo();

	double LaptopDiscount = Laptop.calculateDiscount();
	System.out.println("Discounted Price:" + LaptopDiscount);
	System.out.println("how do this work");

	LaptopDiscount -= Laptop.calculateDiscount();
}
