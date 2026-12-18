import java.util.Scanner;
class SwitchCase
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String day = sc.nextLine();
        switch(day)
        {
            case "monday":
                System.out.println("working day 1");
                break;
            case "tuesday":
                System.out.println("Working day 2" );
                break;
            case "wednesday":
                System.out.println("working day 3");
                break;
            case "thrusday":
                System.out.println("Working day 4" );
                break;
            case "friday":
                System.out.println("working day 5");
                break;
            case "saturday":
                System.out.println("Working day 6" );
                break;
            case "sunday":
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid input");
                break;
            
        }
        sc.close();
    }
}