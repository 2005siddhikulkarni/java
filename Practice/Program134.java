/*
    Input : 4
    Output : -4  -3   -2   -1    
*/

import java.util.Scanner;

class Program134
{

    public static void Pattern(int iNo)
    {
        int iCnt = 0;

        for(iCnt = -iNo; iCnt < 0; iCnt++)
        {
            System.out.print(iCnt + "\t");
        }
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