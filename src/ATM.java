public class ATM {
    private boolean busy = false;

    public synchronized void useATM(String customerName) {
        System.out.println(customerName + " ATM-ə yaxınlaşdı...");

        while (busy) {
            try {
                System.out.println(customerName + " gözləyir...");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        busy = true;
        System.out.println(customerName + " ATM-i istifadə edir...");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void leaveATM(String customerName) {
        System.out.println(customerName + " ATM-dən çıxdı.");
        busy = false;
        notifyAll();
    }
}

