
import java.util.Scanner;

public class student{
    String name;
    int no;
    student(){
    
        name="welcomesamuvelfamily";
        no=2;
        System.out.println("welcome");
    }
    student(String name,int no){
        System.out.println("Name is"+name);
        System.out.println("No is"+no);

    }

public static void main(String[] args){
    String entry1;
    int entry2;
    Scanner input = new Scanner(System.in);
    student s1 =new student();
    student s=new student("johan",2);
    System.out.println("name is"+s1.name);
    System.out.println("no is"+s1.no);
    
    System.out.println("Enter name");
    entry1= input.nextLine();
    System.out.println("Enter the number");
    entry2=input.nextInt();
    student s2=new student(entry1,entry2);
    s1=null;
    }
}
