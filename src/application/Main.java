package application;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class Main {

	public static void main(String[] args) throws ParseException {
		
		
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Insira os dados do cliente:");
		System.out.print("Nome: ");
		String name = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.next();
		System.out.print("Data de nascimento (DD/MM/YYYY): ");
		String birthDateInput = sc.next();
		LocalDate birthDate = LocalDate.parse(birthDateInput, fmt1);
		
		
		System.out.println("Insira os dados do pedido:");
		System.out.print("Status: ");
		sc.nextLine();
		String status = sc.next();
		
		
		Order order = new Order(LocalDateTime.now(), OrderStatus.valueOf(status), new Client(name, email, birthDate));
		
		
		System.out.print("Quantos items tem neste pedido? ");
		int quantityItems = sc.nextInt();
		sc.nextLine();
		
		
		for (int i=1;i<=quantityItems;i++) {
			System.out.println("Insira os dados do item " + i + ":");
			System.out.print("Nome do produto: ");
			String nameProduct = sc.nextLine();
			System.out.print("Preço do produto: ");
			double price = sc.nextDouble();
			System.out.print("Quantidade: ");
			int quantity= sc.nextInt();
			sc.nextLine();
			
			OrderItem orderItem = new OrderItem(quantity, price, new Product(nameProduct, price));
			order.addItem(orderItem);
		}
		
		
		System.out.println();
		System.out.println(order);

		sc.close();
	}
}
