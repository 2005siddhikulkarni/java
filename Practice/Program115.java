import java.util.Scanner;

class Program115
{
    public static int countDigits(int iNo)
    {
        int iDigit = 0, iCount = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iCount++;
            iNo = iNo / 10; 
        }

        return iCount;
    }
    
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0, iRet = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        iRet = countDigits(iValue);
        System.out.println("Number of digits in the number: " + iRet);
    }
}