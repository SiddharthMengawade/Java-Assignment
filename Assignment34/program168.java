import java.util.*;

class program168{

    public static void Display(int iNo1, int iNo2){

        if(iNo1<=iNo2){

            System.out.print(iNo1+"\t");

            Display(iNo1+1, iNo2);
        }
    }

    public static void main(String Arg[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Ending number:");
        int iValue2 = sc.nextInt();

        Display(iValue1, iValue2);
    }
}