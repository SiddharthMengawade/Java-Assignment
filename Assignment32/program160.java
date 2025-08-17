import java.util.*;

class program160
{
    public static void Pattern(String src)
    {
        char Arr[] = src.toCharArray();

        for(int i = 0; i<Arr.length; i++)
        {
            for(int j = 0; j<Arr.length; j++)
            {
                if(Arr[j]>='A' && Arr[j]<='Z')
                {
                    int ascii = 0;
                    ascii = Arr[j];
                    ascii = ascii + 32;
                    Arr[j] = (char)ascii;
                }
                System.out.print(Arr[j]+"\t");
            }
            System.out.println();
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        Pattern(str);
    }
}