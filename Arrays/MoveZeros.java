package Arrays;

import java.util.Arrays;

public class MoveZeros {
    public static void main(String[] args) {
        int[] ar={1,2,0,0,3,4,5,0};

        int[] a= new int[ar.length];
        int count=0;

        for(int i=0; i<ar.length; i++)
        {
            if(ar[i]!=0)
            {
                a[count++]=ar[i];
            }
        }

        while(count<ar.length)
        {
            a[count++]=0;
        }

        System.out.println(Arrays.toString(a));
    }
    
}
