package semana05x03;

	import java.util.Arrays;

	public class ejercicio19x5 {
	    static int producto(int a, int b) {
	        if (b == 0) return 0;
	        return a + producto(a, b - 1);
	    }

	    static void permutar(int[] a, int k) {
	        if (k == a.length) {
	            System.out.println(Arrays.toString(a));
	            return;
	        }
	        for (int i = k; i < a.length; i++) {
	            int t = a[k]; a[k] = a[i]; a[i] = t;
	            permutar(a, k + 1);
	            t = a[k]; a[k] = a[i]; a[i] = t;   
	        }
	    }

	    public static void main(String[] args) {
	        System.out.println("6 * 7 = " + producto(6, 7));
	        permutar(new int[] { 1, 2, 3 }, 0);
	    }
	}
	
	