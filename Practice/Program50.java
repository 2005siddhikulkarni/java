import java.util.Scanner;

class Iteration
{
    public void display(int iNo)
    {
        int iCnt = 0;

        if(iNo <= 0)
        {
            System.out.println("Invalid input");
            return;
        }

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.println("Jay Ganesh...");
        }
    }
}

class Program50
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the frequency: ");
        iValue = scanner.nextInt();

        Iteration iteration = new Iteration();

        iteration.display(iValue);
    }
    
}
