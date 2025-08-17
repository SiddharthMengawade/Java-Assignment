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

        System.out.println("Enter the elements:");
        for(int i = 0; i<Arr.length; i++)
        {
            Arr[i] = sc.nextInt();
        }

    }

    public boolean Chk()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number to check in array:");
        int iValue1 = sc.nextInt();

        boolean flag = false;

        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] == iValue1)
            {
                flag = true;
                break;
            }
            else
            {
                flag = false;
            }
        }

        return flag;
    }
}
class program101
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int iValue = sc.nextInt();

        ArrayX pobj = new ArrayX(iValue);
        pobj.Accept();
        boolean bRet = pobj.Chk();


        if(bRet == true)
        {
            System.out.println("Elements is present");

        }
        else
        {
            System.out.println("Elements is not present");
        }
    }
}