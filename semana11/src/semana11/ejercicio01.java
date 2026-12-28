package semana11;
import java.util.Arrays;
public class ejercicio01 {
	public static void burbuja (int[]xVector) {
		int n = xVector.length;
		int i,j;
		for (i=0;1< n -i;i++) {
			for (j=i+1;j<n;j++) {
				if(xVector [i]>xVector[j]) {
					int temp=xVector[j];
					xVector [i]=xVector[j];
					xVector [j]=temp;
				
				}
			}
		}
	}
	public static void main(String[]args) {
         int[] vA = {7, 5, 8, 4, 3, 1, 9, 8, 89}; 
        System.out.println("Arreglo original: " + Arrays.toString(vA));
        burbuja(vA);
        System.out.println("Arreglo ordenado: " + Arrays.toString(vA));
    }
}
	