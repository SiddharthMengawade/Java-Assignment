import java.util.*;

class program136
{
    public static void StrCpyX(String src, String src1)
    {
        char Arr[] = src.toCharArray();
        
       char Arr1[] = new char[Arr.length];

       for(int i = 0; i<Arr.length; i++)
       {
          Arr1[i] = Arr[i];
       }

    //    for(int i = 0; i<Arr1.length; i++)
    //    {
    //     System.out.print(Arr1[i]);
    //    }
    src1 = new String(Arr1);
    System.out.println(src1);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String str = sc.nextLine();

        String str1 = "";


        StrCpyX(str, str1);
    }
}