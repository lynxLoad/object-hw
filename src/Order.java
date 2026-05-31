import java.util.Arrays;
import java.util.Objects;

public class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Заказ[" +
                "заказчик='" + customer + '\'' +
                ", корзина=" + Arrays.toString(basket) +
                ']';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(customer, order.customer) && equalsBaskets(order.basket);
    }

    public boolean equalsBaskets(Product[] basket) {
        if (this.basket.length != basket.length) return false;
        for (int i = 0; i < basket.length; i++) {
            if (!Objects.equals(this.basket[i], basket[i])) {
                return false;
            }
        }
        return true;
    }
}










