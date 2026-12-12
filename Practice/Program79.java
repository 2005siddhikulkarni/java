import java.util.Scanner;


class Program79
{
    static int Factorial(int iNo)
    {
        int iCnt = 0, iFact = 0;

        iFact = 1;
        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            iFact = iFact * iCnt;
        }

        return iFact;
    }

    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        iRet = Factorial(iValue);
        System.out.println("Factorial is: " + iRet);

    }
}