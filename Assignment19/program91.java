import java.util.*;

class ArrayX
{
    public int Arr[];

    public ArrayX(int iNo)
    {
        Arr = new int[iNo];
    }

    public void Accept()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Elements:");

        for(int i = 0; i<Arr.length; i++)
        {
            Arr[i] = sc.nextInt();

        }
    }
    public void Display()
    {
        System.out.println("Entered Elements are:");
        for(int i = 0; i<Arr.length; i++)
        {
            System.out.println(Arr[i]);
        }
    }
    public int Difference()
    {
        int EvenSum = 0;
        int OddSum = 0;
        for(int i = 0;i<Arr.length; i++)
        {
            if(Arr[i] % 2 == 0)
            {
                EvenSum = EvenSum + Arr[i];
            }
            else
            {
                OddSum = OddSum + Arr[i];
            }
        }

        return EvenSum - OddSum;
    }

}
class program91
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the elements that you want to store:");
        int iValue = sc.nextInt();

        ArrayX aobj = new ArrayX(iValue);

        aobj.Accept();
        aobj.Display();
        
        int iRet = aobj.Difference();

        System.out.println("Result is :"+iRet);




    }
}