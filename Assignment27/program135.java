import java.util.*;

class program135
{
    public static void StrRev(String src)
    {
        char Arr[] = src.toCharArray();

       int First = 0;
       int Last = Arr.length - 1;
       char Temp;

       while(First <= Last)
       {
        Temp = Arr[First];
        Arr[First] = Arr[Last];
        Arr[Last] = Temp;

        First++;
        Last--;
          
       }
       String src1 = new String(Arr);
       //Src = Arr[].toString();

    //   for(int i = 0; i<Arr.length; i++)
    //   {
    //     System.out.print(Arr[i]);
    //   }

    System.out.println(src1);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        StrRev(str);
    }
}