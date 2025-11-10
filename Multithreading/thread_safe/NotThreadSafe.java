package thread_safe;

import java.util.ArrayList;

import org.w3c.dom.events.EventException;

public class NotThreadSafe extends Thread{

    public static void main(String[] args) {
        
        ArrayList<Integer> list=new ArrayList<Integer>();

        Thread t1=new Thread(()->{
            for(int i=0; i<=5; i++)
            {
                list.add(i);
            }
        });

        Thread t2=new Thread(()->{
            for(int i=6; i<=10; i++)
            {
                list.add(i);
            }
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }catch(Exception e)
        {
            e.printStackTrace();
        }

        System.out.println(list);
        System.out.println(list.size());


        
    }

    
}