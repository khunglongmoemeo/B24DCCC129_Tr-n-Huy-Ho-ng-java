import java.util.ArrayList;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Order {
    String customer;
    ArrayList<Product> products = new ArrayList<>();
    String paymentMethod;

    Order(String customer, String paymentMethod) {
        this.customer = customer;
        this.paymentMethod = paymentMethod;
    }

    void addProduct(Product p) {
        products.add(p);
    }

    double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.price;
        }
        return total;
    }

    void checkout() {
        double total = calculateTotal();
        if (paymentMethod.equalsIgnoreCase("cash")) {
            System.out.println("Khách hàng: " + customer +
                    ". Tổng tiền: " + total + ". Thanh toán tiền mặt thành công.");
        } else if (paymentMethod.equalsIgnoreCase("credit")) {
            System.out.println("Khách hàng: " + customer +
                    ". Tổng tiền: " + total + ". Thanh toán bằng thẻ tín dụng thành công.");
        } else if (paymentMethod.equalsIgnoreCase("momo")) {
            System.out.println("Khách hàng: " + customer +
                    ". Tổng tiền: " + total + ". Thanh toán bằng ví Momo thành công.");
        } else {
            System.out.println("Phương thức thanh toán không hợp lệ!");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 15000000);
        Product p2 = new Product("Chuột", 200000);
        Product p3 = new Product("Bánh mì", 15000);

        Order order1 = new Order("Nguyễn Văn A", "cash");
        order1.addProduct(p1);
        order1.addProduct(p2);
        order1.checkout();

        Order order2 = new Order("Nguyễn Văn B", "momo");
        order2.addProduct(p3);
        order2.addProduct(p2);
        order2.checkout();
    }
}
