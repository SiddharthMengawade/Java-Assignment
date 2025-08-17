import java.util.*;

class program154
{
    public static void WhiteSpace(String src)
    {
        char Brr[] = src.toCharBrray();
        char Brr1[] = new char[Brr.length];
        int i = 0;
        int j = 0;

        while(i<Brr.length)
        {
            if(Brr[i] ==' ')
            {
                while(i<Brr.length&& Brr[i] ==' ')
                {
                    i++;
                }
            }
            else if(Brr[i] != ' ')
            {
                while((i<Brr.length && Brr[i] != ' ') && (j<Brr1.length && Brr[i]!=' '))
                {
                    Brr1[j] = Brr[i];
                    j++;
                    i++;
                }
                  Brr1[j] = ' ';
                j++;
                
            }
          
        }
        src = new String(Brr1);
        System.out.println(src);
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sc.nextLine();

        WhiteSpace(str);
    }
}