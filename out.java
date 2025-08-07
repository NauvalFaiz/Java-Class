package Hal;
public class out {
    public static void main(String[] args) {
         int waktu = 40;    
         int jam = 0;
         double b = 12.0;
         float g = 1552F;
         
         if (waktu < 0) {
            System.out.println("jam malam");
         }else if (waktu > 50) {
            System.out.println("jam Pagi");
         }else{
            System.out.println("jam siang");
         }
         while (g < 6) {
            System.out.println(g);
           g++;
        }
        for (int f = 0; f < 10; f++) {
         System.out.println("      " +f);
        }
        int[][] Mobil = {{1,2,3,4}, {5,6,7,8}};
        for (int[] row : Mobil) {
            for (int i : row) {
                System.out.println(i);
            }
        }
    }
    
}
