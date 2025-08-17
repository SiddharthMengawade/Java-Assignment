import java.util.*;

class program36
{
    public static double CircleArea(float fNo)
    {
        double PI = 3.14;
        double Area = 0.0;
        float Radius = fNo;

        Area = PI * Radius * Radius;

        return Area; 


    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Radius:");
        float fValue = sc.nextFloat();

        double dRet = CircleArea(fValue);

        System.out.println(dRet);
    }
}