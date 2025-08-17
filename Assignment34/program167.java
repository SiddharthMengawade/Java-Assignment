import java.util.*;

class program167{

    public static void Display(int iNo1, int iNo2){

        if(iNo2>=iNo1){

            System.out.print(iNo2+"\t");

            Display(iNo1,iNo2-1);
        }
    }

    public static void main(String Arg[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue1 = sc.nextInt();

        System.out.println("Enter the Ending Number:");
        int iValue2 = sc.nextInt();

        Display(iValue1, iValue2);
    }
}