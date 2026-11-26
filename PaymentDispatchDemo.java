class payment{
    void processPayment(double amount){
        System.out.println("Processing payment of rs:"+amount);
    }
}

class Creditcard extends payment{
    @Override
    void processPayment(double amount){
        System.out.println("Processing payment of rs through credit card:"+amount);
    }
}
class UPI extends payment{
    @Override
    void processPayment(double amount){
        System.out.println("Processing payment of rs through upi:"+amount);
    }
}
class paypal extends payment{
    @Override
    void processPayment(double amount){
        System.out.println("Processing payment of rs: through paypal"+amount);
    }
}

public class PaymentDispatchDemo {
    public static void main(String[] args) {
        payment p;
        p = new Creditcard();
        p.processPayment(1500);
        p = new UPI();
        p.processPayment(200);
        p=new paypal();
        p.processPayment(4000);
    }
}
