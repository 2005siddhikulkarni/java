import java.util.Scanner;

class Program84 
{
    public static int SumFactors(int iNo)
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 1; iCnt <= (iNo / 2); iCnt++)
        {
            if((iNo % iCnt)== 0)
            {
                iSum = iSum + iCnt; 
            }
        }

        return iSum;
    }
    
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        iRet = SumFactors(iValue);
        System.out.println("Summation of factors is: " + iRet);
    }
    
}
