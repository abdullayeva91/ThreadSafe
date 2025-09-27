package BankAccountTask;

public class BankAccount {
    private int balance;
    private volatile boolean running= true;

    public BankAccount(int balance) {
        this.balance = balance;
    }
    public synchronized  void deposit (int amount){
        if (!running){
            System.out.println(Thread.currentThread().getName()+"emeliyyat dayandirildi");
            return;
        }
        balance+=amount;
        System.out.println(Thread.currentThread().getName()+"+ "+amount+" Elave edildi ");
        notifyAll();

    }
    public synchronized void withdraw(int amount) throws InterruptedException {
        while (running && balance < amount){
            System.out.println(Thread.currentThread().getName()+"Balans catismir"+balance+"Gozleyin");
            wait();
             if (!running){
                 System.out.println(Thread.currentThread().getName()+"-"+amount+"Cixarildi. Yeni balans"+balance);
                 return;
             }
        }
        this.balance-=amount;
    }
}
