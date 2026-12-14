import java.util.Scanner;
public class Q102CountUppercaseLowercaseCharacter {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the input : ");
        String str = sc.nextLine();
        int Uppercase = 0;
        int Lowercase = 0;
        for(int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);
            if(Character.isUpperCase(ch)){
                Uppercase++;
            }
            if(Character.isLowerCase(ch)){
                Lowercase++;
            }
        }
        System.out.println("Uppercase : " + Uppercase);
        System.out.println("Lowecase : " + Lowercase);
    }
}
