import java.util.*;

class program138
{
    public static void CpyCap(String src, String src1)
    {
        char Arr[] = src.toCharArray();

        char Arr1[] = new char[Arr.length];

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>='A' && Arr[i]<='Z')
            {
                Arr1[i] = Arr[i];
            }
        }

        src1 = new String(Arr1);
        System.out.println(src1);
    }
    public static void main(String Arg[])
    {

    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the String :");
    String str = sc.nextLine();

    String str1 = "";

    CpyCap(str,str1);

   }  

}