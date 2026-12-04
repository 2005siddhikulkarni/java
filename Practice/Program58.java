import java.util.Scanner;

class Program58
{
    public static void display(int iNo)
    {
        int iCnt = 0;

        iCnt = 1;
        while(iCnt <= iNo)
        {
            System.out.println(iCnt + " Jay Ganesh...");

            iCnt++;
            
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
