import java.util.*;

class program139
{
    public static void StrCpySmall(String src, String src1)
    {
        char Arr[] = src.toCharArray();

        char Arr1[] = new char[Arr.length];

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>='a' && Arr[i]<='z')
            {
                Arr1[i] = Arr[i];
            }

            else if(Arr[i] == ' ')
            {
                Arr1[i] = ' ';
            }
        }

        // for(int i = 0; i<Arr1.length; i++)
        // {
        //     System.out.print(Arr1[i]);
        // }

        src1 = new String(Arr1);
        System.out.println(src1);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String :");
        String str = sc.nextLine();

        String str1 = "";

        StrCpySmall(str, str1);
    }
}