// import java.util.*;

// class program92
// {
//     public static void ChkIndex(int Arr[], int iNo)
//     {
//         boolean bflag = false;
//         int iPos = 0;

//         for(int i = 0; i<Arr.length; i++)
//         {
//             if(Arr[i] == iNo)
//             {
//                 bflag = true;
              
//                 iPos = i;
//             }  

//         }

//         if(bflag == true)
//         {
//               System.out.println("Elements is present");
//               System.out.println("Index of Number is :"+iPos);

//         }
//         else
//         {
//              System.out.println("Eleements is not present");

//         }
      
//     }
//     public static void main(String Arg[])
//     {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter the size that you want to store elemets:");
//         int iValue = sc.nextInt();


//         int Arr[] = new int[iValue];

//         System.out.println("Enter the elements:");
//         {
//             for(int i = 0; i<Arr.length; i++)
//             {
//                 Arr[i] = sc.nextInt();
//             }
//         }
        
//         System.out.println("Enter the elements that you want to check");
//         int iValue1 = sc.nextInt();

//         ChkIndex(Arr, iValue1);
//     }
// }

import java.util.*;

class ArrayX
{
    public int Arr[];

    public ArrayX(int iNo)
    {
        Arr  = new int[iNo];

    }

    public void Accept()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Eleements:");
        for(int i = 0; i<Arr.length; i++)
        {
            Arr[i] = sc.nextInt();
        }
    }
    public int[] Display()
    {
        int iCnt=0;
        System.out.println("Number which divisisble by 5 are :");
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] % 5 ==0)
            {
              iCnt++;
            }
        }
        int Brr[] = new int[iCnt];

        int j=0;
        for(int i = 0; i<Arr.length; i++)
        {
            if(Arr[i] % 5 == 0)
            {
              Brr[j]=Arr[i];
              j++;
            }
        }
        return Brr;


    }

}
class program92
{
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int iValue = sc.nextInt();

        ArrayX aobj = new ArrayX(iValue);
        aobj.Accept();
        //int iRet = aobj.Display();

        int[] Crr = aobj.Display();
        for(int i = 0; i < Crr.length; i++)
        {
            System.out.println(Crr[i]);
        }
        
    }
}