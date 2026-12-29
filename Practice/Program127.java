import java.util.Scanner;

class Display
{

    public void Pattern(int iNo)
    {

        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.print("* \t");
        }

        System.out.println();

    }

}

class Program127
{
    public static void main(String A[])
    {

        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();
        
        Display display = new Display();
        display.Pattern(iValue);
        
    }
}