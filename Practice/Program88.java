import java.util.Scanner;

class Program88 
{
    public static void CheckPrime(int iNo)
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 1; iCnt <= iNo/2; iCnt++)
        {
            if((iNo % iCnt)== 0)
            {
                iSum = iSum + iCnt;
            }
        }

        if(iSum == 1)
        {
            System.out.println("It is a prime number");
        }

        else
        {
            System.out.println("It is not a prime number");
        }
    }
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        CheckPrime(iValue);

    }
    
}
