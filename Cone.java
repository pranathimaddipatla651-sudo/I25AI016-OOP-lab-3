package FigPackage;
//import java.util.Scanner;
class Cone extends figure
{
  double n,s;
  Cone(double n,double s)
  {
    this.n=n;
    this.s=s;
  }
  public void calcArea()
  {
   /* Scanner sc=new Scanner(System.in);
    System.out.println("enter n and s value:");
    n=sc.nextDouble();
    s=sc.nextDouble();*/
    a=PI*n*s;
    //sc.close();

  }
  public void calcVol()
  {
    v=PI*s*n/3;
  }
  public void DispArea()
  {
    System.out.println("area of cone:"+a);
  }
  public void Dispvol()
  {
    System.out.println("volume of cone:"+v);
  }

}
