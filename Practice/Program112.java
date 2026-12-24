import java.util.Scanner;

class Digit
{
   public void displayOddDigits(int iNo)
   {
        int iDigit = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iDigit = iNo % 10;

            if((iDigit % 2) != 0)
            {
                System.out.print(iDigit + "\t");
            }

            iNo = iNo / 10;
        }

   }

}

class Program112
{   
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Digit digit = new Digit();
        digit.displayOddDigits(iValue);

    }

}
