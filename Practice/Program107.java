import java.util.Scanner;

class Digit
{
    public int sumDigits(int iNo)
    {
        int iDigit = 0, iSum = 0;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iSum = iSum + iDigit;
            iNo = iNo / 10;
        }

        return iSum;
    }
}

class Program107
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Eneter the number: ");
        iValue = scanner.nextInt();

        Digit digit = new Digit();
        iRet = digit.sumDigits(iValue);

        System.out.println("Summation of digits in number is: " + iRet);

    }
}