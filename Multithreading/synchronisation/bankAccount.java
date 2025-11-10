package synchronisation;

public class bankAccount  {
    int balance=1000;

    synchronized public void withdraw(int amount)
    {
        if(balance>=amount)
        {
            System.out.println(Thread.currentThread().getName()+"Cash is withdrawing..."+amount);
            balance=balance-amount;
            System.out.println(Thread.currentThread().getName()+"cash is withdrawn successfully..and remaining balance"+balance);
        }
        else
        {
            System.out.println(Thread.currentThread().getName()+"insufficent balance..");
        }
    }


    
}
