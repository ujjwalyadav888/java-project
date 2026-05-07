import java.util.*;

class product {
    int id;
    String productName;
    int price;

    product(int id, String productName, int price) {
        this.id = id;
        this.productName = productName;
        this.price = price;
    }

    void show() {
        System.out.println(id + " " + productName + " " + price);
    }
}

class cart{
    product[] products = new product[10];
    int count = 0;

    void addProduct(product p) {
        products[count] = p;
        count++;
    }

    void showCart() {

        System.out.println("\nProducts in Cart:");

        for (int i = 0; i < count; i++) {
            products[i].show();
        }
    }

    int totalPrice() {

        int total = 0;

        for (int i = 0; i < count; i++) {
            total += products[i].price;
        }

        return total;
    }
}

class Order {

    int orderId;
    cart cart;

    Order(int orderId, cart cart) {
        this.orderId = orderId;
        this.cart = cart;
    }

    void placeOrder() {

        System.out.println("\n===== ORDER DETAILS =====");
        System.out.println("Order ID: " + orderId);

        cart.showCart();

        System.out.println("Final Total = ₹" +
                cart.totalPrice());
    }
}

abstract class PaymentProcessor {

abstract void processPayment(int amount);
}

class CreditCardPayment extends PaymentProcessor {

@Override
void processPayment(int amount) {

System.out.println("pay ₹" + amount +
" using Credit Card");
}
}

class PayPalPayment extends PaymentProcessor {

@Override
void processPayment(int amount) {

System.out.println("Pay ₹" + amount +
" using PayPal");
}
}
class cryPto extends PaymentProcessor {

@Override
void processPayment(int amount) {

System.out.println("Pay ₹" + amount +
" using Crypto");
}
}
class UPI extends PaymentProcessor {

@Override
void processPayment(int amount) {

System.out.println("Pay ₹" + amount +
" using UPI");
}
}

public class eCommerce {
    public static void main(String[] args) {
        product p1 = new product(1, "leptop", 55000);
        product p2 = new product(2, "leptop", 55000);
        product p3 = new product(3, "leptop", 55000);
        product p4 = new product(4, "leptop", 55000);
        p1.show();
        p2.show();
        p3.show();
        p4.show();
        cart c1 = new cart();
        cart c2 = new cart();
        cart c3 = new cart();
        cart c4 = new cart();
        c1.addProduct(p1);
        c2.addProduct(p2);
        c3.addProduct(p3);
        c4.addProduct(p4);
        c1.showCart();
        c2.showCart();
        c3.showCart();
        c4.showCart();
        int total = c1.totalPrice()+c2.totalPrice()+c3.totalPrice()+c4.totalPrice();
        System.out.println("\nTotal Price = ₹" + total);
        
        PaymentProcessor payment;

        payment = new CreditCardPayment();
        payment.processPayment(total);

        payment = new PayPalPayment();
        payment.processPayment(total);
        payment = new cryPto();
        payment.processPayment(total);
        payment = new UPI();
        payment.processPayment(total);
    }
}


