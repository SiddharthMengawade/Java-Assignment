import java.util.*;

class program58
{
    public void Pattern(int iNo)
    {
        for(int i = 1; i<=iNo; i++)
        {
            System.out.print(i+"\t*\t");
        }

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        program58 pobj = new program58();

        pobj.Pattern(iValue);
    }
}