import java.util.*;

class program126
{
    public static void StrLwrx(String str)
    {
        char Arr[] = str.toCharArray();

        int ascii = 0, i= 0;
       

        for( i = 0; i<Arr.length; i++)
        {
            if(Arr[i]>='A' && Arr[i]<='Z')
            {
                 ascii = Arr[i];
                ascii = ascii + 32;
                Arr[i] = (char)ascii;

            }
        }
        System.out.println(Arr);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string :");
        String src = sc.nextLine();

        StrLwrx(src);
    }
}