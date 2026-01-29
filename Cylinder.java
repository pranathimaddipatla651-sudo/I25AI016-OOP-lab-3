package FigPackage;
//import java.util.Scanner;
public class Cylinder extends figure
{
    double h,r;
    Cylinder(double h,double r){
      this.h=h;
      this.r=r;
    }
  public void calcArea()
  {
    /*Scanner sc=new Scanner(System.in);
    System.out.println("enter h ad r value:");
    h=sc.nextDouble();
    r=sc.nextDouble();*/
    a=2*PI*r*h;
    //sc.close();
  }
  public void calcVol()
  {
    v=PI*r*r*h;
  }
  public void DispArea()
  {
    System.out.println("area of Sphere:"+a);
  }
  public void Dispvol()
  {
    System.out.println("volume of Sphere:"+v);
  }

}