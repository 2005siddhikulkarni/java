import java.util.Scanner;

class Program95 
{
    public static boolean CheckPrime(int iNo)
    {
        int iCnt = 0;
        boolean bFlag = true;

        for(iCnt = 2; iCnt <= iNo/2; iCnt++)
        {
            if((iNo % iCnt)== 0)
            {
                bFlag = false;
            }
        }

        return bFlag;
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
            System.out.println(iValue + " is a prime number");
        }

        else
        {
            System.out.println(iValue + " is not a prime number");
        }
    }
    
}
