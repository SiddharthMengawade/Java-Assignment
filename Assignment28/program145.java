import java.util.*;

class program144
{
    public static void SortArray(int Arr1[])
    {
        for(int i = 0; i< Arr1.length; i++)
        {
            if(Arr1[i]!=0)
            {
                Arr1[i] = Arr1[i];

                System.out.println(Arr1[i]);
                
            }
            
        }

       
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