import java.util.Scanner;

class Iteration
{
    public int Summation(int iNo)
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            iSum = iSum + iCnt;
        }

        return iSum;
    }
}

class Program78
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Iteration iteration = new Iteration();

        iRet = iteration.Summation(iValue);
        System.out.println("Addition is: " + iRet);
    }
}