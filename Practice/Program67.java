import java.util.Scanner;

class Program67
{
    public static void Display(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt+= 2)
        {
            System.out.print(iCnt + "\t");
        }

        System.out.println();
    }
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the frequency: ");
        iValue = scanner.nextInt();

        Display(iValue);
    }
    
}
