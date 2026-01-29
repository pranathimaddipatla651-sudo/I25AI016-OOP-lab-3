package FigPackage;

import java.util.Scanner;

public class Demo
{
  public static void main(String[] args)
  {
    double a,b,d,e,f;
    Scanner sc=new Scanner(System.in);
    System.out.println("enter n and s value:");
    a=sc.nextDouble();
    b=sc.nextDouble();
    Cone c=new Cone(a,b);
    c.calcArea();
    c.calcVol();
    c.DispArea();
    c.Dispvol();
    System.out.println("enter R value:");
    d=sc.nextDouble();
    Sphere sh=new Sphere(d);
    sh.calcArea();
    sh.calcVol();
    sh.DispArea();
    sh.Dispvol();
    System.out.println("enter h ad r value:");
    e=sc.nextDouble();
    f=sc.nextDouble();
    Cylinder ch=new Cylinder(e,f);
    ch.calcArea();
    ch.calcVol();
    ch.DispArea();
    ch.Dispvol();
  
    sc.close();
  }
  
}
