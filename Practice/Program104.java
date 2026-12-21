import java.util.Scanner;

class Digit
{
    public static void displayDigits(int iNo)
    {
        int iDigit = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iNo = iNo / 10;
            System.out.println("Digit is: " + iDigit);
        }
    }
}

class Program104
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Digit.displayDigits(iValue);

    }
}