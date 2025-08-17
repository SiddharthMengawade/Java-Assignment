import java.util.*;

class program137
{
    public static void StrCpyX(String src, String src1, int iNo1)
    {
        char Arr[] = src.toCharArray();

        char Arr1[] = new char[Arr.length];

        for(int i = 0; i<iNo1; i++)
        {
            Arr1[i] = Arr[i];
        }

        src1 = new String(Arr1);
        System.out.println("Copied string is: "+src1);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String str = sc.nextLine();

        String str1 = "";

        System.out.println("Enter the number to copy string that number");
        int iValue = sc.nextInt();

        StrCpyX(str, str1, iValue);
    }
}