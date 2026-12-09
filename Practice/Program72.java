import java.util.Scanner;

class Arithmatic
{
    public void CheckDivisible(int iNo)
    {
        if((iNo % 5)== 0)
        {
            System.out.println("It is divisible");
        }

        else
        {
            System.out.println("It is not divisible");
        }
    }

}

class Program72
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Arithmatic arithmatic = new Arithmatic();

        arithmatic.CheckDivisible(iValue);

    }
    
}
