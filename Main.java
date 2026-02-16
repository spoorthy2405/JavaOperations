package Assignment;
import java.util.*;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter text: ");
        String text=sc.nextLine();
        System.out.println("Options");
        System.out.println("1. Shout");
        System.out.println("Sleep");
        System.out.println("Reverse");
        System.out.println("exit");
        int choice=sc.nextInt();
        TestOperation shout= s->s.toUpperCase()+"!!!";
        TestOperation sleep=s->s.toLowerCase()+":(";
        TestOperation reverse=s->new StringBuilder(s).reverse().toString();
        TestOperation selected;
        switch(choice){
            case 1:selected=shout; break;
            case 2:selected=sleep; break;
            case 3:selected=reverse; break;
            default:  System.out.println("Invalid choice"); return;
        }
        String res=selected.apply(text);
        System.out.print(res);



        }



    }
    

