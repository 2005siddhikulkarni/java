import java.util.Scanner;

class Program128
{

    public static void Pattern(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.print("$ \t");
        }

        System.out.println();
        
    }

    public static void main(String A[])
    {

        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Pattern(iValue);

    }
}