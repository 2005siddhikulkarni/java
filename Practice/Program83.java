import java.util.Scanner;

class Program83 
{
    public static void DisplayFactors(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= (iNo / 2); iCnt++)
        {
            if((iNo % iCnt)== 0)
            {
                System.out.print(iCnt + "\t");
            }
        }
    }
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        DisplayFactors(iValue);

    }
    
}
