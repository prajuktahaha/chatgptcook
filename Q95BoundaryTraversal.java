import java.util.Scanner;
public class Q95BoundaryTraversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows : ");
        int rows = sc.nextInt();
        System.out.println("Enter the columns : ");
        int cols = sc.nextInt();
        int [][] arr = new int [rows][cols];
        System.out.println("Enter the elements : ");
        int top = 0 ;
        int left = 0;
        int bottom = rows - 1;
        int right = cols - 1;
        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < cols ; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        for(int j = left ; j <= right ; j++){
            System.out.print(arr[top][j] + " ");
        }
        top++;
        if(top <= bottom){
            for(int i = top ; i <= bottom ; i++){
              System.out.print(arr[i][right] + " ");
            }
        }
        right--;
        if(top <= bottom){
            for(int j = right ; j >= left ; j--){
               System.out.print(arr[bottom][j] + " ");
            }
        }
        bottom--;
        if(left <= right){
            for(int i = bottom  ; i >= top ; i--){
               System.out.print(arr[i][left] + " ");
            }
        }
        left++;
    }
}
