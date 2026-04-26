## 📦 Sistema de Sumário de Pedidos
Este projeto é uma aplicação de console desenvolvida em Java para exercitar conceitos fundamentais de Programação Orientada a Objetos (POO). O objetivo é registrar um pedido com múltiplos itens, associar um cliente e calcular o valor total com base na composição de diferentes classes.

## 🚀 Tecnologias e Conceitos Utilizados
Neste projeto, apliquei conceitos avançados de Java para garantir um código limpo e organizado:

- Composição de Objetos: Estrutura de relacionamento entre as classes Order, OrderItem, Product e Client.

- Enumerações (Enums): Utilizado para definir os status do pedido (OrderStatus).

- StringBuilder: Empregado no método toString da classe Order para gerar o sumário do pedido de forma eficiente, otimizando o uso de memória.

- Manipulação de Datas: Uso de LocalDateTime e formatação com DateTimeFormatter.

- Lógica de Negócio: Cálculo de subtotal de itens e total geral do pedido.

## 🛠️ Como Funciona
A aplicação solicita os seguintes dados ao usuário:

1. Dados do Cliente: Nome, E-mail e Data de Nascimento.

2. Dados do Pedido: Status atual e a quantidade de itens que o pedido terá.

3. Itens do Pedido: Para cada item, é solicitado o nome do produto, o preço e a quantidade.

Ao final, o sistema exibe um Sumário do Pedido detalhado, incluindo o instante do pedido, o cliente associado e a lista de itens com seus respectivos preços e totais.

## 💻 Exemplo de Saída

```text
Enter client data:
Name: Alex Green <-- Input
Email: alex@gmail.com <-- Input
Birth date (DD/MM/YYYY): 20/10/1985 <-- Input
Enter order data:
Status: PROCESSING <-- Input
How many items to this order? 2 <-- Input
Enter #1 item data:
Product name: TV <-- Input
Product price: 1000.00 <-- Input
Quantity: 1 <-- Input
Enter #2 item data:
Product name: Mouse <-- Input
Product price: 40.00 <-- Input
Quantity: 2 <-- Input

ORDER SUMMARY:
Order moment: 20/04/2024 18:30:00
Order status: PROCESSING
Client: Alex Green (20/10/1985) - alex@gmail.com
Order items:
TV, $1000.0, Quantity: 1, Subtotal: $1000.0
Mouse, $40.0, Quantity: 2, Subtotal: $80.0
Total price: $1080.0
```
