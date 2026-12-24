import java.util.Scanner;

class Digit
{
    public int sumDigits(int iNo)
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
}

class Program114 
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Digit digit = new Digit();
        iRet = digit.sumDigits(iValue);
        System.out.println("Summation of digits in the number is: " + iRet);
    }
    
}
