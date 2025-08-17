import java.util.*;

class program146
{
    public static void RemoveSimlr(String src)
    {
        src = src.trim();
        src = src.replaceAll("\\s+", " ");

        String Arr[] = src.split(" ");

        String Arr1[] = new String[Arr.length];
        int count = 0;
        


        for(int i = 0; i<Arr.length; i++)
        {
           for(int j = i+1; j<Arr.length; j++)
           {
              if(Arr[i] == Arr[j])
              {
                count++;
              }
              if(Arr[i] != Arr[j])
              {
                  Arr1[i] = Arr[i];
              }
              
              if(count == 1)
              {
                Arr1[i] = Arr[i];
              }
              
           }
           count = 0;

        }

        for(int i = 0; i<Arr1.length; i++)
        {
            System.out.println(Arr1[i]);
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        RemoveSimlr(str);
    }
}