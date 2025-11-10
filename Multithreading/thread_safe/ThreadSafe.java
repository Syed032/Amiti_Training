package thread_safe;

import java.util.Hashtable;
import java.util.Vector;

public class ThreadSafe {
    public static void main(String[] args) {
        Vector<Integer> v=new Vector<>();

        Hashtable<Integer,Integer> ht=new Hashtable<>();

        Thread t1=new Thread(()->{
            for(int i=0; i<=5; i++)
            {
                v.add(i);
                ht.put(i, i);
            }
        });

        Thread t2=new Thread(()->{
            for(int i=6; i<10; i++)
            {
                v.add(i);
                ht.put(i, i);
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

        System.out.println(v);
        System.out.println(ht);


    }
    
}