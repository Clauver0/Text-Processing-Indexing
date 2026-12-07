package id.ac.usd.ti.wawan.ir;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import jsastrawi.morphology.Lemmatizer;

public class stemmer {
     // Menyimpan seluruh kata dasar dari file root-words.txt.
      private final Set<String> kamus = new HashSet<>();

     // Daftar aturan awalan
    private static final String[][] awal = {
        {"",""},
        {"memper",""}, {"diper",""}, {"menge",""}, {"penge",""},
        {"meny","s"}, {"meng","k"}, {"mem","p"}, {"men","t"},
        {"peny","s"}, {"peng","k"}, {"pem","p"}, {"pen","t"},
        {"meny",""}, {"meng",""}, {"mem",""}, {"men",""}, {"me",""},
        {"peny",""}, {"peng",""}, {"pem",""}, {"pen",""}, {"per",""}, {"pe",""},
        {"ber",""}, {"be",""}, {"ter",""}, {"te",""}, {"di",""}, {"ke",""}, {"se",""}
    };

    // Daftar akhiran 
    private static final String[] akhir = {"", "kan", "lah", "kah", "an", "tah", "pun", "nya", "mu", "ku", "i"};

     // Membaca file root-words.txt (kamus bawaan JSastrawi)
      // lalu memasukkan setiap kata ke HashSet kamus.
    public void isiKamus() throws Exception {
         // Ambil file kamus dari dalam JAR JSastrawi
        InputStream in = Lemmatizer.class.getResourceAsStream("/root-words.txt");
        
        // Jika file tidak ditemukan
        if (in == null) {
            throw new Exception("root-words.txt tidak ditemukan");
        }

        // Baca file baris demi baris (try-with-resources menutup file otomatis)
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in))) {
            String baris;
            // baca satu baris; ulangi sampai file habis (null)
            while ((baris = br.readLine()) != null) {
                // Buang spasi di tepi dan ubah ke huruf kecil
                baris = baris.trim().toLowerCase();
                 // Simpan ke kamus jika baris tidak kosong
                if (!baris.isEmpty()) kamus.add(baris);
            }
        }
    }
   
     // mengubah satu kata menjadi kata dasar
    public String stem(String text) {
        // samakan ke huruf kecil agar cocok dengan kamus
        text = text.toLowerCase();
         // jika kata sudah ada di kamus, langsung kembalikan
        if (kamus.contains(text)) return text;

        // ulangi untuk setiap akhiran
          for(int i=0; i < akhir.length;i++){
            // ambil akhiran ke-i
           String terakhir =akhir[i];
            // jika kata tidak berakhiran itu, lompat ke akhiran berikutnya
           if(!text.endsWith(terakhir))continue;
           // buang akhiran dari kata (contoh: "makanan" - "an" = "makan")
           String  a =text.substring(0,text.length()-terakhir.length());
           // ulangi untuk setiap awalan
           for(int j=0;j<awal.length;j++){
                // ambil pasangan {awalan, pengganti} ke-j
               String awalan []=awal[j];
               // jika kata tidak diawali awalan itu, lompat ke awalan berikutnya
               if(!a.startsWith(awalan[0]))continue;
               // buang awalan, lalu tambahkan huruf pengganti di depan
               String dataB= awalan[1]+ a.substring(awalan[0].length());
               // terima jika minimal 3 huruf dan ada di kamus
               if(dataB.length()>=3 && kamus.contains(dataB)){
                // ketemu: kembalikan sebagai kata dasar
               return dataB;
               }
           }
       }
       // tidak ada yang cocok: kembalikan kata asli
       return text;
   }

//    Untuk mengecek berapa kata dasar yang ada di kamus
    public int jumlahKamus() {
        return kamus.size();
    }
}

