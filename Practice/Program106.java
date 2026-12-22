import java.util.Scanner;

class Digit
{
    public int countDigits(int iNo)
    {
        int iDigit = 0, iCount = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iNo = iNo / 10;
            iCount = iCount + 1;
        }

        return iCount;
    }
}

class Program106
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Eneter the number: ");
        iValue = scanner.nextInt();

        Digit digit = new Digit();
        iRet = digit.countDigits(iValue);

        System.out.println("Count of digits in number: " + iRet);

    }
}