import java.util.Scanner;

class Program86
{
    public static boolean CheckPerfect(int iNo)
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 1; iCnt <= iNo/2; iCnt++)
        {
            if((iNo % iCnt)== 0)
            {
                iSum = iSum + iCnt;
            }
        }

        if(iNo == iSum)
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

        System.out.println("Enter the number: \n");
        iValue = scanner.nextInt();

        bRet = CheckPerfect(iValue);

        if(bRet == true)
        {
            System.out.println("It is a perfect number");
        }

        else
        {
            System.out.println("It is not a perfect number");
        }

    }
    
}
