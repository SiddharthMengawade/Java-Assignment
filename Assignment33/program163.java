import java.util.*;

class program163{

    public static void Display(int iNo){

        if(iNo>=1)
        {
            System.out.print(iNo+"\t");

            Display(iNo-1);
        }
    }


    public static void main(String Arg[]){

        Scanner sc = new Scanner(System.in); 

        System.out.println("Enter the Number:");
        int iValue = sc.nextInt();

        Display(iValue);
    }
}