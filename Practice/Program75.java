import java.util.Scanner;

class Program75
{
    static void CheckDivisible(int iNo)
    {
        if((iNo % 3)== 0) 
        {
            if((iNo % 5)== 0)
            {
                System.out.println("It is divisible");
            }

            else
            {
                System.out.println("It is not divisible");
            }  
        }

        else
        {
            System.out.println("It is not divisible");
        }
    }
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        CheckDivisible(iValue);

    }
}