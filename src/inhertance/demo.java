package inhertance;

public class demo {
    public static void main(String[] args){
    Veryadvcalci obj1=new Veryadvcalci();
    int r1=obj1.add(17,5);
    int r2=obj1.sub(17,5);
    int r3=obj1.Div(15,5);
    int r4=obj1.Mul(13,2);
    double r5=obj1.power(2,3);
    System.out.println("the addition is"+r1 +" the sub is "+ r2+" the multiplaction is : "+r3+" Division is :"+r4 );
    System.out.println("the power is "+ r5);
    }
}
