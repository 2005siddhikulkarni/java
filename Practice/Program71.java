import java.util.Scanner;

class Arithmatic
{
    public static void CheckDivisible(int iNo)
    {
        if((iNo % 3)== 0)
        {
            System.out.println("It is divisible");
        }

        else
        {
            System.out.println("It is not divisible");
        }
    }

}

class Program71 
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Arithmatic.CheckDivisible(iValue);

    }
    
}
