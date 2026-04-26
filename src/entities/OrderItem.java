package entities;

public class OrderItem {
	
	private Integer quantity;
	private double Price;
	
	private Product product;
	
	public OrderItem () {
	}

	public OrderItem(Integer quantity, double price, Product product) {
		this.quantity = quantity;
		Price = price;
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return Price;
	}

	public void setPrice(double price) {
		Price = price;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}
	
	public double subTotal() {
		return Price * quantity;
	}
	
	
	public String toString() {
		return product.getName() + ", " 
	+ String.format("%.2f", product.getPrice()) 
	+ ", Quantidade: " 
	+ quantity 
	+ ", Subtotal: R$" 
	+ String.format("%.2f", subTotal());
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
