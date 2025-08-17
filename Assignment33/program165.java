import java.util.*;

class program165{

    public static void Display(int iNo, int iNo1, char ch){

        if(iNo1<=iNo){

            System.out.print(ch+"\t");

            Display(iNo, iNo1+1, (char)(ch + 1));
        }

    }


    public static void main(String Arg[]){

        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the Number :");
        int iValue = sc.nextInt();

        Display(iValue, 1, 'a');
    }
}