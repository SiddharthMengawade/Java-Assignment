import java.util.*;

class program141
{
    public static void StrRev(String src)
    {
        src = src.trim();
        src = src.replaceAll("\\s+", " ");

        char Arr[] = src.toCharArray();

        int iStart = 0;
        int iEnd = Arr.length - 1;
        char Temp;

        while(iStart<=iEnd)
        {
            Temp = Arr[iStart];
            Arr[iStart] = Arr[iEnd];
            Arr[iEnd] = Temp;

            iStart++;
            iEnd--;
        }
        String src1 = new String(Arr);
        System.out.println(src1);


    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String :");
        String str = sc.nextLine();

        StrRev(str);
    }
}