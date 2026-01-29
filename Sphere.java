package FigPackage;
//import java.util.Scanner;

public class Sphere extends figure
{
    double R;
    Sphere(double R)
    {
        this.R=R;
    }
  public void calcArea()
  {
    /*Scanner sc=new Scanner(System.in);
    System.out.println("enter R value:");
    R=sc.nextDouble();*/
    a=4*PI*R*R;
   // sc.close();
    
  }
  public void calcVol()
  {
    v=(PI*R*R*R*4)/3;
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
