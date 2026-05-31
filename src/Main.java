public class Main {
    public static void main(String[] args) {
        System.out.println();

        Product curd = new Product(1, "Творог", 115, "Молочное");
        Product curd2 = new Product(1, "Творог", 115, "Молочное");
        Product curdRedPrice = new Product(2, "Творог Красная цена", 40, "Молочное");

        System.out.println("=== Товары ===");
        System.out.println(curd);
        System.out.println(curd2);
        System.out.println(curdRedPrice);
        System.out.println();

        System.out.println("=== Сравнение товаров ===");
        System.out.println("curd.equals(curd2): " + curd.equals(curd2));
        System.out.println("curd.equals(curdRedPrice): " + curd.equals(curdRedPrice));

        Product milk = new Product(3, "Молоко", 80, "Молочное");
        Product bread = new Product(4, "Хлеб", 45, "Выпечка");
        Product cheese = new Product(5, "Сыр", 200, "Молочное");

        Product[] basket1 = {curd, milk, bread};
        Product[] basket2 = {curd2, milk, bread};
        Product[] basket3 = {cheese, milk, bread};

        Order order1 = new Order("Иван Петров", basket1);
        Order order2 = new Order("Иван Петров", basket2);
        Order order3 = new Order("Иван Петров", basket3);
        System.out.println();

        System.out.println("=== Заказы ===");
        System.out.println(order1);
        System.out.println(order2);
        System.out.println();

        System.out.println("=== Сравнение заказов ===");
        System.out.println("order1.equals(order2): " + order1.equals(order2));
        System.out.println("order1.equals(order3): " + order1.equals(order3));
    }
}