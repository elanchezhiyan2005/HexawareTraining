@FunctionalInterface
interface Payment {

    
    void pay(double amount);

    
    default void generateReceipt() {
        System.out.println("Receipt generated!");
    }

    
    static void displayInfo() {
        System.out.println("Online Payment System");
    }
}


class UPI implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}

class Main {
    public static void main(String[] args) {

        UPI upi = new UPI();

        upi.pay(500);

        upi.generateReceipt();

        Payment.displayInfo();
    }
}