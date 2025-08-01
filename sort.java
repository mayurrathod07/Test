public class sort{
    public static void main(String args[])
    {
        int j;
        int[] arr = {3,1,2,8,4};
        for(int i=0;i<=4;i++)
        {
            for( j=i+1;j<=4;j++)
            if(arr[i]>arr[j])
            {
                 arr[i] = arr[i] + arr[j];
                 arr[j] = arr[i] - arr[j];
                 arr[i] = arr[i] - arr[j];
            }
            
        }

        for(int i=0;i<=5;i++)
        {
            System.out.println("Sorted Array "+arr[i]);

        }


    }
}