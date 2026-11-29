import java.util.Scanner;

class Min
{
    public int Minimum(int iNo1, int iNo2, int iNo3, int iNo4)
    {
        if((iNo1 < iNo2) && (iNo1 < iNo3) && (iNo1 < iNo4))
        {
            return iNo1;
        }

        else if((iNo2 < iNo1) && (iNo2 < iNo3) && (iNo2 < iNo4))
        {
            return iNo2;
        }

        else if((iNo3 < iNo1) && (iNo3 < iNo2) && (iNo3 < iNo4))
        {
            return iNo3;
        }

        else
        {
            return iNo4;
        }
    }
}
class Program43
{
    
    public static void main(String A[]) 
    {
        Scanner scanner = new Scanner(System.in);

        int iValue1 = 0, iValue2 = 0, iValue3 = 0, iValue4 = 0, iResult = 0;

        System.out.println("Enter the first number: ");
        iValue1 = scanner.nextInt();

        System.out.println("Enter the second number: ");
        iValue2 = scanner.nextInt();

        System.out.println("Enter the third number: ");
        iValue3 = scanner.nextInt();

         System.out.println("Enter the fourth number: ");
        iValue4 = scanner.nextInt();

        Min min = new Min();

        iResult = min.Minimum(iValue1, iValue2, iValue3, iValue4);
        System.out.println("Minimum is: " + iResult);
        
    }
    
}
