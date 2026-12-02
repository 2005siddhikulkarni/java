import java.util.Scanner;

class Program54 
{
    public static void display(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.println("--------------------");
            System.out.println(iCnt + " Jay Ganesh...");
            System.out.println("--------------------");
        }
    }
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the frequency: ");
        iValue = scanner.nextInt();

        display(iValue);

    }
    
}
