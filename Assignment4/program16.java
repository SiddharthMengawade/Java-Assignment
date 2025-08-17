import java.util.*;

class program16
{
    public static int MultFact(int iNo)
    {
        int iMult = 1;
        for(int i = 1; i<=iNo/2; i++)
        {
            if(iNo % i == 0)
            {
                iMult = iMult * i;
            }
        }
        return iMult;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        int iRet = MultFact(iValue);

        System.out.println("Multiplication of factor is :"+iRet);

    }
}