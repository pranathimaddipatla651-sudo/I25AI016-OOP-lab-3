import java.util.Scanner;
class X
{
    int i,j;
    X(int i,int j)
    {
        this.i=i;
        this.j=j;
    }
    public int sum()
    {
      //  Scanner sc=new Scanner(System.in);
      // System.out.println("enter i and j values:");
       // i=sc.nextInt();
       //j=sc.nextInt();
        return i+j;
        //sc.close();
    }
}
class Y extends X
{
    Y(int i,int j)
    {
      super(i,j);
    }
    int difference()
    {
        return i-j;
    }
}
class Z extends Y
{
    Z(int i,int j)
    {
      super(i,j);
    }
   int product()
   {
    return i*j;
   } 
}
public class MultilevelInheritance
{
    public static void main(String[] args)
    {
        int a,b;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter i and j values:");
        a=sc.nextInt();
        b=sc.nextInt();
        Z z = new Z(a,b);
        System.out.println("sum:"+z.sum());
        System.out.println("difference:"+z.difference());
        System.out.println("product:"+z.product());

        sc.close();

    }
     
}