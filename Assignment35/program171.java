import java.util.*;

class program171
{

    public static void Diaplay(int iNo1, int iNo2)
    {
        if(iNo2>=iNo1)
        {
            System.out.print(iNo2+"\t"+"*\t");

            Diaplay(iNo1, iNo2-1);
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        Diaplay(1,iValue); 
    }
}