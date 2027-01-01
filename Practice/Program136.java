/*
    Input : 4
    Output : -4  -3   -2   -1   0   1   2   3   4
*/

import java.util.Scanner;

class Printing
{
    public void Pattern(int iNo)
    {
        int iCnt = 0;

        for(iCnt = -iNo; iCnt <= 0; iCnt++)
        {
            System.out.print(iCnt + "\t");
        }

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.print(iCnt + "\t");
        }

    }
}

class Program136
{
    
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Printing printing = new Printing();
        printing.Pattern(iValue);

    }

}