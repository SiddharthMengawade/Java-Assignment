import java.util.*;

class program38
{
    public static int KMtoMeter(int iNo)
    {
       // 1km = 1000 Meter
        int Meter = 1000;
        int Km = 0;

        Km = iNo * Meter;

        return Km;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the distance:");
        int iValue = sc.nextInt();

        int iRet = KMtoMeter(iValue);

        System.out.println(iRet);
    }
}