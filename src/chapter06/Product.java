package chapter06;

public class Product {

	String name;
	int price;
	float discountRate;
	
	public Product() {
		// TODO Auto-generated constructor stub
	}

	public Product(String name, int price, float discountRate) {
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}

	public Product(String name, int price) {
		this.name = name;
		this.price = price;
	}
	
	public int getDiscountPrice() {
		return (int)(price - (price*discountRate));
	}
	
	public void showInfo() {
		System.out.println("상품명: " + name + " | 가격: " + price + " | 할인율: "+ discountRate + " | 할인된 가격: "+getDiscountPrice());
	
	}

}
