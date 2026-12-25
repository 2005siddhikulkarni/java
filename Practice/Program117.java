import java.util.Scanner;

class Digit
{
    public float avgDigits(int iNo)
    {
        int iDigit = 0, iSum = 0, iCount = 0;
        float fAvg = 0.0f;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iDigit = iNo % 10;

            iSum = iSum + iDigit;
            iCount++;

            iNo = iNo / 10;
        }

        fAvg = (float)iSum / iCount;

        return fAvg;

    }
}

class Program117
{   
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;
        float fRet = 0.0f;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Digit digit = new Digit();
        fRet = digit.avgDigits(iValue);
        System.out.println("Average of digits in the number: " + fRet);
    }
}