/*
    Input : 6
    Output : 1  2  3  4   5   6
*/

import java.util.Scanner;

class Print
{
    public static void Pattern(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.print(iCnt + "\t");
        }

        System.out.println();

    }

}

class Program130
{
    
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Print.Pattern(iValue);

    }
}