import java.util.Scanner;

class Digit
{
    public void displayDigits(int iNo)
    {
        int iDigit = 0;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            System.out.println(iDigit);
            iNo = iNo / 10;
        }
       
    }
}

class Program109
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Eneter the number: ");
        iValue = scanner.nextInt();

        Digit digit = new Digit();
        digit.displayDigits(iValue);

    }
}