import java.util.Scanner;

class Program91
{
    public static boolean CheckPrime(int iNo)
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 2; iCnt <= iNo/2; iCnt++)
        {
            if((iNo % iCnt)== 0)
            {
                iSum = iSum + iCnt;
            }
        }

        if(iSum == 0)
        {
            return true;
        }

        else
        {
           return false; 
        }
    }
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;
        boolean bRet = false;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        bRet = CheckPrime(iValue);

        if(bRet)
        {
            System.out.println("It is a prime number");
        }

        else
        {
            System.out.println("It is not a prime number");
        }

    }
    
}
