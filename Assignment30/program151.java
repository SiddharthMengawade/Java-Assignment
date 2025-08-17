import java.util.*;

class program151
{
    public static void main(String Arg[])
    {
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the Number for array size:");
      int iValue = sc.nextInt();

      int Arr[] = new int[iValue];

      System.out.println("Entered the values: ");
      for(int i = 0; i<Arr.length; i++)
      {
         Arr[i] = sc.nextInt();
      }

      int j = 0;


      for(int i = 0; i<Arr.length; i++)
      {
        if(Arr[i] != 0)
        {
            int Temp = Arr[i];
            Arr[i] = Arr[j];
            Arr[j] = Temp;
            j++;
        }
          
      }

      for( j = 0; j<Arr.length; j++)
      {
        System.out.println(Arr[j]);
      }

    }
}