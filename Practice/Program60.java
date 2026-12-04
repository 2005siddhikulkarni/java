import java.util.Scanner;

class Iteration
{
    public static void display(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.println(iCnt);
        }

    }
}

class Program60
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the frequency: ");
        iValue = scanner.nextInt();

        Iteration.display(iValue);

    }

    
}
