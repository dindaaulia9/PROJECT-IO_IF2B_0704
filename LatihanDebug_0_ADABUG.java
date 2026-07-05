public class LatihanDebug_0_ADABUG {
    public static void main(String[] args) {
        int[] stokBuku = {5, 3, 0, 8};
        String judul = null;

        for (int i = 0; i < stokBuku.length; i++) {          //bug 1           
            System.out.println("Stok ke-" + i + ": " + stokBuku[i]);   //bug 2  
        }

        boolean stokHabis = false;
        if (stokHabis) {                            //bug 3              
            System.out.println("Stok habis");
        } else {
            System.out.println("Stok tersedia");
        }

        System.out.println(judul.length());  // BONUS: akan NullPointerException
    }
}
