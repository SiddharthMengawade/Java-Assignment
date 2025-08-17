import java.util.*;

class program37
{
    public static double RectArea(float fWidth, float fHeight)
    {
        double Area = 0.0;

        Area = fWidth * fHeight;

        return Area;
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Width:");
        float fValue1 = sc.nextFloat();

        System.out.println("Enter the Height:");
        float fValue2 = sc.nextFloat();

        double dRet = RectArea(fValue1, fValue2);

        System.out.println(dRet);
    }
}