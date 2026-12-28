package semana2x02;
import java.util.Random;
class semana6{
    public static void main(String[] args) {
        Random ndn = new Random();
        int[] xA = new int[20];
        for (int i=0; i<20; i++){
            xA[i] = ndn.nextInt(20);
            System.out.printf("%d ", xA[i]);
        } 
    }
}