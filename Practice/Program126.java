class Display
{

    public static void Pattern(int iNo)
    {

        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.print("* \t");
        }

        System.out.println();

    }

}

class Program126
{
    public static void main(String A[])
    {
       
        Display.Pattern(7);
        
    }
}