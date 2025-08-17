import java.util.*;

class program177
{
    public static void Pattern(int iNo1, int iNo2, int iNo3, int iNo4)
    {
        for(int i = 1; i<=iNo1; i++)
        {
            for(int j = 1; j<=iNo3; j++)
            {
                for(int k = 1; k<=iNo2; k++)
                {
                    for(int l = 1; l<=iNo4; l++)
                    {
                        System.out.print("*");
                    }
                    System.out.print(' '+"\t");
                }

                System.out.println(' '+"\t");
            }
            System.out.println(' '+"\t");
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the out row String:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the out coulString:");
        int iValue2 = sc.nextInt();

        System.out.println("Enter the inn row String:");
        int iValue3 = sc.nextInt();

        System.out.println("Enter the inncoukmn String:");
        int iValue4 = sc.nextInt();

        Pattern(iValue1, iValue2, iValue3, iValue4);
    }
}