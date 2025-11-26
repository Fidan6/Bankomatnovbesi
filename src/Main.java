//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();

        Runnable customerTask = () -> {
            String name = Thread.currentThread().getName();
            atm.useATM(name);
            atm.leaveATM(name);
        };

        Thread c1 = new Thread(customerTask, "Customer-1");
        Thread c2 = new Thread(customerTask, "Customer-2");
        Thread c3 = new Thread(customerTask, "Customer-3");

        c1.start();
        c2.start();
        c3.start();

    }
}