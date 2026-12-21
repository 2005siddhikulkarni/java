import java.util.Scanner;

class Digit
{
    public int countDigits(int iNo)
    {
        int iDigit = 0;
        int iCount = 0;
        
        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iCount++;
            iNo = iNo / 10;
        }

        return iCount;
    }
}

class Program105
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Digit digit = new Digit();
        iRet = digit.countDigits(iValue);

        System.out.println("Count of digits in the number is: " + iRet);
    }
}