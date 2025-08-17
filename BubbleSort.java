

public class BubbleSort {

    public static void main(String[] args)
    {
        System.out.println("The input array is:");
        int arr[]={60,50,40,30,20,10};
        printArray(arr);
        bubblesort(arr);
        System.out.println("The output Array is:");
        printArray(arr);
    }

    /**
     *
     * @param arr
     */
    public static void bubblesort(int arr[])
    {
        int n=arr.length;
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-1-i;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }


    }

    /**
     *
     * @param arr
     */
    public static void printArray(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            if(i!=(arr.length-1))
                 System.out.print(arr[i]+",");
            else
                System.out.print(arr[i]);
        }
        System.out.println();
    }
}