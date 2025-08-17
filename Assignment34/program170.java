import java.util.*;

class program169{

    public static void Display(int iNo1, int iNo2, char ch){

        if(iNo1<=iNo2){

            System.out.print(ch+"\t");

            Display(iNo1+1,iNo2,(char)(ch + 1));
        }
    }

    public static void main(String arg[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int iValue1 = sc.nextInt();

        Display(1, iValue1, 'A');
    }
}