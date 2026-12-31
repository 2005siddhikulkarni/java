/*
    Input : 4
    Output : 4  3   2   1   0 
*/

import java.util.Scanner;

class Print
{

    public void Pattern(int iNo)
    {
        int iCnt = 0;

        for(iCnt = iNo; iCnt >= 0; iCnt--)
        {
            System.out.print(iCnt + "\t");
        }

        System.out.println();
        
    }
}


class Program133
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