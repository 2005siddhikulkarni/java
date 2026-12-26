import java.util.Scanner;

class Program118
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

    public static float avgDigits(int iNo)
    {
        int iSum = 0, iCount = 0;
        float fAvg = 0.0f;

        iSum = sumDigits(iNo);
        iCount = Count(iNo);

        fAvg = (float)iSum / iCount;

        return fAvg;

    }

    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;
        float fRet = 0.0f;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        fRet = avgDigits(iValue);
        System.out.println("Average of digits in the number is: " + fRet);

    }
}