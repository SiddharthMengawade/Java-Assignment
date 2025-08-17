import java.util.*;

class program39
{
    public static double FhtoCs(float fTemp)
    {
        //1 Celsius = (fahrenheit - 32) * 5/9

        float fahrenheit = fTemp;
        double Celsius = (fahrenheit - 32) * 5/9;

        return Celsius;

    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the temperature in fahrenheit:");
        float fValue = sc.nextFloat();

        double dRet = FhtoCs(fValue);

        System.out.println(dRet);
    }
}