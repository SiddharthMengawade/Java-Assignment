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
    public void Display()
    {
        System.out.println("Entererd Eleements are:");
        for(int j = 0; j<Arr.length; j++)
        {
            System.out.println(Arr[j]);
        }
    }

    public int[] DisplayDiv()
    {
        int iCnt = 0;
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] % 2 == 0 && Arr[i] % 5 == 0)
            {
                iCnt++;

            }
        }
   
        int j = 0;
        int Brr[] = new int[iCnt];
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] % 5 ==0 && Arr[i] % 2 ==0)
            {
                Brr[j] = Arr[i];
                j++;
            }
        }
        return Brr;
    }
}
class program93
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Array size:");
        int iValue = sc.nextInt();

        ArrayX aobj = new ArrayX(iValue);
        aobj.Accept();
        aobj.Display();


        int[] Crr = aobj.DisplayDiv();
        System.out.println("Even and divisible Numbers are :");
        for(int i = 0; i<Crr.length; i++)
        {
            System.out.println(Crr[i]);
        }


    }
}