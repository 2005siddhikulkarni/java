import java.util.Scanner;

class Program59 
{
    public static void display(int iNo)
    {
        int iCnt = 0;

        iCnt = 1;
        do
        {
            System.out.println("Jay Ganesh...");
            iCnt++;
        }while(iCnt <= iNo);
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
