import java.util.Scanner;

class Program70
{
    public static int Multiplication(int iNo)
    {
        int iMul = 0, iCnt = 0;

        iMul = 1;
        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            iMul = iMul * iCnt;
        }

        return iMul;
    }
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Enter the frequency: ");
        iValue = scanner.nextInt();

        iRet = Multiplication(iValue);
        System.out.println("Multiplication is: " + iRet);

    }

    
}
