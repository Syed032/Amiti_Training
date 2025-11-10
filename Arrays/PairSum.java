package Arrays;

import java.util.HashSet;
public class PairSum {
    public static void main(String[] args) 
    {
        int[] arr = {2, 7, 11, 15,3,6};

        int target=9;
        
        for(int i=0; i<arr.length; i++)
        {
            for(int j=i+1; j<arr.length; j++)
            {
                if(target==arr[i]+arr[j])
                System.out.println(arr[i]+" "+arr[j]);
            }
        }
        
    }
}

