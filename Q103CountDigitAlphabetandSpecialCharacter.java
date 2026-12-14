import java.util.Scanner;
public class Q103CountDigitAlphabetandSpecialCharacter {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("input : ");
        String str = sc.nextLine();
        int Alphabet = 0;
        int digit = 0;
        int spch = 0;
        for(int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);
            if(Character.isLetter(ch)){
                Alphabet++;
            }
            else if(Character.isDigit(ch)){
                digit++;
            }
            else if(ch != ' '){
                spch++;
            }
        }
        System.out.println("Alphabet : " + Alphabet);
        System.out.println("Digits : " + digit);
        System.out.println("Special Character : " + spch);
    }
}
