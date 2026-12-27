import java.util.Scanner;

class Digit
{

    public int Reverse(int iNo)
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

        return iRev;
    }   

}

class Program121
{  
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Digit digit = new Digit();
        iRet = digit.Reverse(iValue);

        System.out.println("The reversed number is: " + iRet);

    }
}