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
        if (in == null) {
            throw new Exception("root-words.txt tidak ditemukan");
        }
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                baris = baris.trim().toLowerCase();
                if (!baris.isEmpty()) kamus.add(baris);
            }
        }
    }

    public String stem(String text) {
        text = text.toLowerCase();
        if (kamus.contains(text)) return text;

          for(int i=0; i < akhir.length;i++){
           String terakhir =akhir[i];
           if(!text.endsWith(terakhir))continue;
           String  a =text.substring(0,text.length()-terakhir.length());
           for(int j=0;j<awal.length;j++){
               String awalan []=awal[j];
               if(!a.startsWith(awalan[0]))continue;
               String dataB= awalan[1]+ a.substring(awalan[0].length());
               if(dataB.length()>=3 && kamus.contains(dataB)){
               return dataB;
               }
           }
       }

       return text;
   }

    public int jumlahKamus() {
        return kamus.size();
    }
}

