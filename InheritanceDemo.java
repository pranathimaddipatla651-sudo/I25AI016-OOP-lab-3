import java.util.Scanner;
class figure
{
    double a,v;
    public void dispArea()
    {
       System.out.println("area:"+a);
    }
    public void dispVolume()
    {
       System.out.println("volume:"+v);
    }

}
class cone extends figure
{
     double h,s,r;
     cone(double x,double y,double r)
     {
       x=h;
       y=s;
       this.r=r;
     }
    public void calcArea()
    {
        /*Scanner sc=new Scanner(System.in);
        System.out.println("enter r,h,s");
        r=sc.nextDouble();
        h=sc.nextDouble();
        s=sc.nextDouble();*/
        a=(Math.PI*r*s); //a=area of  cone
        v=(Math.PI*r*r*s*h)/3;//volume of cone
       /*  figure f=new figure();
        f.dispArea();
        f.dispVolume();*/
        dispArea();
        dispVolume();
       // sc.close();
    }
}
public class InheritanceDemo
{
    public static void main(String[] args)
    {
        double a,b,d;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter r,h,s");
        a=sc.nextDouble();
        b=sc.nextDouble();
        d=sc.nextDouble();
        cone c=new cone(a,b,d);
        c.calcArea();

        sc.close();
    }
}