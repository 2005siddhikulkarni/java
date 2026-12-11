import java.util.Scanner;

class Program76
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iCnt = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        for(iCnt = 1; iCnt <= iValue; iCnt++)
        {
            System.out.print(iCnt + "\t");
        }

    }
}