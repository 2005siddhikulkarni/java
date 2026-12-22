import java.util.Scanner;

class Digit
{
    public int sumDigits(int iNo)
    {
        int iSum = 0;

        while(iNo != 0)
        {
            iSum = iSum + (iNo % 10);
            iNo = iNo / 10;
        }

        return iSum;
    }
}

class Program108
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