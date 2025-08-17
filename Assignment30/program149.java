import java.util.*;

class program149
{
    public static void StrRevTogle(String src1)
    {
        src1 = src1.trim();
        src1 = src1.replaceAll("\\s+"," ");

        char Arr1[] = src1.toCharArray();

        int iStart = 0;
        int iEnd = Arr1.length-1;
        char Temp;
        int ascii = 0;

        for(int i = 0; i<Arr1.length; i++)
        {
            if(Arr1[i]>='a' && Arr1[i]<='z')
            {
                ascii = Arr1[i];
                ascii = ascii - 32;
                Arr1[i] = (char)ascii;

            }
            else if(Arr1[i]>='A' && Arr1[i]<='Z')
            {
                ascii = Arr1[i];
                ascii = ascii + 32;
                Arr1[i] = (char)ascii;

            }


        }
        
        while(iStart<=iEnd)
        {
            Temp = Arr1[iStart];
            Arr1[iStart] = Arr1[iEnd];
            Arr1[iEnd] = Temp;

            iStart++;
            iEnd--;
        }

        src1 = new String(Arr1);
        System.out.println(src1);

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        StrRevTogle(str);
    }
}