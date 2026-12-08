import java.util.Scanner;

class Program68 
{
    public static int Summation(int iNo)
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            iSum = iSum + iCnt;
        }

        return iSum;
    }
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Enter the frequency: ");
        iValue = scanner.nextInt();

        iRet = Summation(iValue);
        System.out.println("Addition is: " + iRet);

    }
    
}
