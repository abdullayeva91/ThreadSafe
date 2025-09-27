package BankAccountTask;

public class BankAccountMain {
    public static void main(String[] args) throws InterruptedException {
        BankAccount bankAccount= new BankAccount(1000);
        Thread deposit= new Thread(()->{
            for (int i=0; i<=5;i++){
                bankAccount.deposit(1000);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
                Thread.currentThread().interrupt();
                System.out.println("Balans artirildi");
            }
        });
        Thread withdraw= new Thread(()->{
            for (int i=0; i<10;i++) {


                try {
                    bankAccount.withdraw(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Balans azaldildi");
            }
        });
        deposit.start();
        withdraw.start();
        deposit.join();
        deposit.join();


    }
}
