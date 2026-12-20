class Digit
{
    public void displayDigits()
    {
        int iNo = 9795;
        int iDigit = 0;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iNo = iNo / 10;
            System.out.println("Digit is: " + iDigit);
        }
    }
}

class Program101
{
    public static void main(String A[])
    {
        Digit digit = new Digit();

        digit.displayDigits();

    }
    
}
