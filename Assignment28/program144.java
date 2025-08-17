import java.util.*;

class program144
{
    public static void SortArray(int Arr1[])
    {
       // int Arr2[] = new int[Arr1.length];
      
        int j = 0;
        int k =0;

        for(int i = 0; i< Arr1.length; i++)
        {
            if(Arr1[i]!=0)
            {
                Arr1[j] = Arr1[i];
                j++;
            }
            
        }

       for(k = j; k<Arr1.length; k++)
       {
           Arr1[k] = 0;
       }

       for(int i = 0; i<Arr1.length; i++)
       {
           System.out.println(Arr1[i]);
       }

       //System.out.println(Arr1)
    }
    public static void main(String Arg[])
    {
       Scanner sc = new Scanner(System.in);

       System.out.println("Enter the size of Array :");
       int iSize = sc.nextInt();

       int Arr[] = new int[iSize];

       System.out.println("Enter the array elements:");
       for(int i = 0; i<iSize; i++)
       {
           Arr[i] = sc.nextInt();
       }


       SortArray(Arr);
    }
}