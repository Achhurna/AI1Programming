package Week3;
import java.util.Scanner;


/**
 * Write a description of class W3_1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class W3_1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input First Number");
        int FNum = sc.nextInt();
        System.out.println("Input Second Number");
        int SNum = sc.nextInt();
        int Sum = FNum+SNum;
        int Diff = FNum-SNum;
        int Mul = FNum*SNum;
        int Div = FNum/SNum;
        int Rem = FNum%SNum;
        System.out.println("SUM is: "+Sum+"\nDifference is: "+Diff+"\nMultiplication is: "+Mul+"\nDivision is: "+Div+"\nRemainder is: "+Rem);
        
    }
}