import java.util.Scanner;
public class Q101VowelsAndConsonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string : ");
        String str = sc.nextLine().toLowerCase();
        int vowels = 0;
        int consonants = 0;
        for(int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                if("aeiou" .indexOf(ch) != -1){
                    vowels++;
                }
                else{
                    consonants++;
                }
            }
        }
        System.out.println("vowels are : " + vowels);
        System.out.println("Consonats are : " + consonants);
    }
}
