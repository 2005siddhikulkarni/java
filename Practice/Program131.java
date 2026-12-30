/*
    Input : 4
    Output : 1  *   2   *   3   *   4   *
*/

import java.util.Scanner;

class Print
{
   
    public void Pattern(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.print(iCnt + "\t * \t");
        }

        System.out.println();

    }

}

class Program131
{
    
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        Print print = new Print();
        print.Pattern(iValue);

    }
}