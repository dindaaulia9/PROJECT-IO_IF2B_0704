import java.util.ArrayList;
import java.util.List;

public class Main{

    public static void main(String[] args) {
        List<Buku> daftarBuku = new ArrayList<>();
        daftarBuku.add(new Buku("Pemrograman 2", 14));
        daftarBuku.add(new Buku("Novel", 2));
        daftarBuku.add(new Buku("Jurnal", 5));

         BukuFileIO.simpanKeFile(daftarBuku, "daftar_buku.txt");
        
        List<Buku> hasilBacaBuku = BukuFileIO.bacaDariFile("daftar_buku.txt");
        for(Buku b : hasilBacaBuku) {
            System.out.println("Jenis Buku : " + b.getJudul() + " ; Stok: " + b.getStok());
        }
    }
}