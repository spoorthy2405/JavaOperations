package Assignment;
import java.util.*;
public class Main2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your choice");
        System.out.println("1.Add");
        System.out.println("2.Subtract");
        System.out.println("3.Multiply");
        System.out.println("4.Divide");
        int n=sc.nextInt();
        System.out.println("Enter the numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        Mathop selected;
switch(n){
    case 1: selected = (x,y) -> x+y; break;
    case 2:selected = (x,y) -> x-y;break;
    case 3:selected = (x,y) -> x*y;break;
    case 4:selected = (x,y) -> x/y; break;
    default: System.out.println("Wrong choice"); return;
}
Double res=selected.operate(a,b);
System.out.println(res);
}
    
}
