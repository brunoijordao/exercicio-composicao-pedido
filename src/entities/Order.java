package entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import entities.enums.OrderStatus;

public class Order {

	DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private LocalDateTime moment;
	private OrderStatus status;
	
	
	private Client client;
	private List<OrderItem> items = new ArrayList<>();
	
	
	public Order() {
	}

	public Order(LocalDateTime moment, OrderStatus status, Client client) {
		this.moment = moment;
		this.status = status;
		this.client = client;
	}
	
	public LocalDateTime getMoment() {
		return moment;
	}

	public void setMoment(LocalDateTime moment) {
		this.moment = moment;
	}

	
	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	
	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	
	public List<OrderItem> getItems() {
		return items;
	}
	
	public void addItem(OrderItem item) {
		items.add(item);
	}
	
	public void removeItem(OrderItem item) {
		items.remove(item);
	}
	
	public double total() {
		double sum = 0;
		for (OrderItem i : items) {
			sum += i.subTotal();
		}
		return sum;
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("RESUMO DO PEDIDO \n");
		sb.append("Momento do pedido: " + moment.format(fmt) + "\n");
		sb.append("Status do pedido: " + status + "\n");
		sb.append("Cliente: " + client.getName() + " (" + client.getBirthDate().format(fmt1) + ") - " + client.getEmail() + "\n");
		sb.append("Itens do pedido: \n");
		for (OrderItem i : items) {
			sb.append(i.toString() + "\n");
		}
		sb.append("Valor total: R$" + String.format("%.2f", total()));
		return sb.toString();
	}
}
