import java.util.*;
public class arrtrans{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of rows : ");
		int row = sc.nextInt();
		System.out.print("Enter number of columns : ");
		int column = sc.nextInt();
		int[][] arr = new int[column][row];
		int[][] tra = new int[column][row];
		for(int i = 0; i < row; i++){
			for(int j = 0; j < column; j++){
			System.out.print("Enter value for array(" + i + ", " + j + ") : ");
			arr[i][j] = sc.nextInt();
			}
		}
		for(int i = 0; i < row; i++){
			for(int j = 0; j < column; j++){
				tra[i][j] = arr[j][i];
			}
		}
		for (int i = 0; i < row; i++){
			for(int j = 0; j < column; j++){
				System.out.print(tra[i][j] + " ");
			}
			System.out.println();
		}
	}
}
