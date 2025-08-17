import java.util.*;

class program115
{
    public static void DisplaySchedule(char chDiv)
    {
        switch(chDiv)
        {
            case 'A':
                System.out.println("Your exam at 7 AM");
                break;
            case 'B':
                System.out.println("Your exam at 8.30 AM");
                break;
            case 'C':
                System.out.println("Your exam at 9.20");
                break;
            case 'D':
                System.out.println("Your exam at 10.30 AM");
                break;
            default:
                System.out.println("Invalid Input");                
        }
    }
    public static void main(String Arg[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Division:");
        char cValue = sc.next().charAt(0);

        DisplaySchedule(cValue);
    }
}