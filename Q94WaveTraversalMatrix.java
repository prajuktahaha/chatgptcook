import java.util.Scanner;
public class Q94WaveTraversalMatrix {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows : ");
        int rows = sc.nextInt();
        System.out.println("Enter the column : ");
        int cols = sc.nextInt();
        int [][] arr = new int [rows][cols];
        System.out.println("enter the system : ");
        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < cols ; i++){
                arr [i][j] = sc.nextInt();
            }
        }
        int top = 0;
        int left = 0;
        int bottom = rows - 1;
        int right  = cols - 1;
        for(int i = top ; i <= bottom ; i++){
            System.out.println(arr[i][right] + " ");
        }
        for(int )
    }
}
