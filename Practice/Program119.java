import java.util.Scanner;

class Program119
{
    public static int Count(int iNo)
    {
        int iCount = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iCount++;

            iNo = iNo / 10;
        }

        return iCount;

    }

    public static int sumDigits(int iNo)
    {
        int iDigit = 0, iSum = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iDigit = iNo % 10;

            iSum = iSum + iDigit;

            iNo = iNo / 10;
        }

        return iSum;

    }

    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iSum = 0, iCount = 0;
        float fRet = 0.0f;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        iSum = sumDigits(iValue);
        iCount = Count(iValue);

        fRet = (float)iSum / iCount;

        System.out.println("Number of digits in the number: " + iCount);
        System.out.println("Summation of digits in the number is: " + iSum);
        System.out.println("Average of digits in the number is: " + fRet);

    }
}