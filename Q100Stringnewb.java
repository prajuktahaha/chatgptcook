import java.util.Scanner;
public class Q100Stringnewb {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String str = sc.nextLine();
        System.out.println("Length : " + str.length());
        for(int i = 0 ; i < str.length() ; i++){
            System.out.println(str.charAt(i));
        }
        System.out.println("The First character : " + " " + str.charAt(0));
        System.out.println("The last Character : " + " " + str.charAt(str.length() - 1));
    }
}
