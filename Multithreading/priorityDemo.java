public class priorityDemo extends Thread {

    @Override
    public void run()
    {
        System.out.println(Thread.currentThread().getName()+"priority"+Thread.currentThread().getPriority());
    }
    public static void main(String[] args) {
        priorityDemo p1=new priorityDemo();
        priorityDemo p2=new priorityDemo();
        priorityDemo p3=new priorityDemo();

        p1.setPriority(Thread.MIN_PRIORITY);
        p2.setPriority(Thread.NORM_PRIORITY);
        p3.setPriority(Thread.MAX_PRIORITY);

        p1.setName("syed");
        p2.setName("abdul");
        p3.setName("rehman");


        p1.start();
        p2.start();
        p3.start();


    }
}