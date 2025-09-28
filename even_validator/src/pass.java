import java.util.Scanner;
public class pass{
    public void dis(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a even number:");
        int i=sc.nextInt();
        while (i%2!=0){
            System.out.println("That is not an even number. Please try agian");
            System.out.print("Enter a even number:");
            i=sc.nextInt();
        }
        System.out.print("You are entered a valid even number: " + i);
    }
    public static void main(String sr[]){
        pass even = new pass();
        even.dis();
    }
}