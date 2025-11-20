package Week3;


/**
 * Write a description of class DataTypeExample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DataTypeExample
{
    public static void main(String[] args)
    {
        
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Integer.BYTES);
        System.out.println(Integer.SIZE);
        
        System.out.println(Float.MAX_VALUE);
        System.out.println(Float.MIN_VALUE);
        System.out.println(Float.BYTES);
        System.out.println(Float.SIZE);
        
        byte b=13;
        byte c=14;
        
        byte d=(byte)(b+c);
        
        float f= 2.33f;
        
        long l=233l;
        
        
        int a=10;
        float g= 2.333f;
        double k=2.44;
        
        int x=a+(int)(g+k);
        
        System.out.println("Value is: "+x);
        
        int y=10;
        int u=4;
        
        float result=(float)y/u;
        System.out.println("Value is: "+result);
        
        
        System.out.println("My name is \n");
        System.out.println("Achhurna");
        
        int length=10;
        int breadth=20;
        
        int per= 2*(length+breadth);
        int area=length*breadth;
        
        System.out.println("perimeter is: "+per+"\nArea is: "+area);
        
        System.out.print("Achhurna");
        System.out.println("Kafle");
        System.out.println("Achhurna");
        
        int p=500;
        int yr=5;
        float r=2.3f;
        
        float si=((float)(p*yr)*r)/100;
        System.out.println("Value is: "+si);
        
        
    }
}