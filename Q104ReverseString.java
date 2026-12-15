import java.util.Scanner;
public class Q104ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string : ");
        String str = sc.nextLine();
        String reversed = "";
        for(int i = str.length() - 1 ; i>= 0 ; i--){
            char ch = str.charAt(i);
            reversed += ch;
        }
        System.out.print(reversed);
    }
}
