import java.util.Scanner;

class Digit
{

    public boolean checkPalindrome(int iNo)
    {
        int iDigit = 0, iRev = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iDigit = iNo % 10;

            iRev = (iRev * 10) + iDigit;

            iNo = iNo / 10;
        }

        if(iRev == iNo) // issue here iNo becomes 0 after the while loop
        {
            return true;
        }

        else
        {
            return false;
        }
    }

}

class Program122
{  
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;
        boolean bRet = false;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Digit digit = new Digit();
        bRet = digit.checkPalindrome(iValue);

        if(bRet == true)
        {
            System.out.println(iValue + " is palindrome");
        }

        else
        {
            System.out.println(iValue + " is not palindrome");
        }

    }
}