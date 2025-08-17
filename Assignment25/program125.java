import java.util.*;

class program125
{
    public static void Reverse(String str)
    {
        char Arr[] = str.toCharArray();

        int iStart = 0;
        int iEnd = Arr.length - 1;
        char Temp = 0;

        while(iStart<=iEnd)
        {
            Temp = Arr[iStart];
            Arr[iStart] = Arr[iEnd];
            Arr[iEnd] = Temp;

            iStart++; 
            iEnd--;
 
        }
        

        System.out.println(Arr);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String src = sc.nextLine();

        Reverse(src);

    }
}