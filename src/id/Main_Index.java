package id;
import id.ac.usd.ti.wawan.ir.*;
import id.ac.usd.ti.wawan.ir.stemmer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import id.ac.usd.ti.wawan.*;


public class Main_Index {

    static stemmer stem = new stemmer();
    static InvertedIndexBasic index = new InvertedIndexBasic();

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String path = "dokumen"; 
        stem.isiKamus();
        File[] files = new File(path).listFiles();

        if (files == null || files.length == 0) {
            System.out.println("Tidak ada file di folder: " + path);
            return;
        }

        for (int i=0;i< files.length;i++) {
            File file =files[i];
            if (!file.isFile()) {
                continue;
            }
            String text = new String(Files.readAllBytes(file.toPath()));
            List<String> terms = proses(text);

            for (int s=0; s< terms.size();s++) {
                String term=terms.get(s);
                index.add(term, file.getName());
            }
        }

       
        boolean jalan = true;
        while (jalan) {
            System.out.println();
            System.out.println("====================INDEXING======================");
            System.out.println("1. Lihat Stemming Data");
            System.out.println("2. Lihat daftar dictionary");
            System.out.println("3. Nambah kata/ dokumen");
            System.out.println("4. Cari Dokumen 1 kata");
            System.out.println("5. Cari Dokumen lebih dari 1 kata");
            System.out.println("6. Exit");
            
            System.out.print("Pilih Menu : ");
            String pilihan = sc.nextLine().trim();

            if (pilihan.equals("1")) {
                lihatStemming(files, sc);

            }else if(pilihan.equals("2")){
             bagainDictionary();
             
            }else if (pilihan.equals("3")){
                tambahDokumen(sc,path);

                files = new File(path).listFiles(); // update daftar file setelah menambah dokumen
                stem.isiKamus();

            }else if (pilihan.equals("4")) {
                System.out.print("Masukkan 1 kata : ");
                String kata = sc.nextLine().trim();
                cari(kata, true);

            } else if (pilihan.equals("5")) {
                System.out.print("Masukkan beberapa kata : ");
                String kalimat = sc.nextLine().trim();
                System.out.print("Mode (1 = AND, 2 = OR) : ");
                String mode = sc.nextLine().trim();
                cari(kalimat, mode.equals("1"));

            } else if (pilihan.equals("6")) {
                System.out.println("Program selesai.");
                jalan = false;

            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }
        sc.close();
    }

    // Tahapan: tokenisasi -> stopword -> stemming
    static List<String> proses(String text) throws IOException {
        List<String> tokens = Preprocessing.tokenize(text);
        List<String> tanpaStopword = Preprocessing.removeStopwords(tokens);

        List<String> hasil = new ArrayList<>();
        for (int k=0;k< tanpaStopword.size();k++) {
            String t= tanpaStopword.get(k);
            hasil.add(stem.stem(t));
        }
        return hasil;
    }

    // Menu 1: tampilkan hasil tiap tahap untuk satu dokumen
    static void lihatStemming(File[] files, Scanner sc) throws IOException {
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ". " + files[i].getName());
        }
        System.out.print("Pilih nomor dokumen : ");

        int nomor;
        try {
            nomor = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Nomor tidak valid.");
            return;
        }
        if (nomor < 1 || nomor > files.length || !files[nomor - 1].isFile()) {
            System.out.println("Nomor tidak valid.");
            return;
        }

        String text = new String(Files.readAllBytes(files[nomor - 1].toPath()));

        List<String> tokens = Preprocessing.tokenize(text);
        List<String> tanpaStopword = Preprocessing.removeStopwords(tokens);
        List<String> hasilStem = new ArrayList<>();
        for (String t : tanpaStopword) {
            hasilStem.add(stem.stem(t));
        }

        System.out.println("Tokenisasi       : " + tokens);
        System.out.println("Setelah stopword : " + tanpaStopword);
        System.out.println("Setelah stemming : " + hasilStem);
    }

    
    static void cari(String query, boolean and) throws IOException {
        List<String> terms = proses(query);

        if (terms.isEmpty()) {
            System.out.println("Query kosong setelah diproses (mungkin stopword).");
            return;
        }
        System.out.println("Query setelah diproses : " + terms);

        String[] kata = terms.toArray(new String[0]);
        LinkedListOrderedUnique<Document> hasil = index.mencari(kata, and);

        if (hasil.isEmpty()) {
            System.out.println("Tidak ada dokumen yang cocok.");
            return;
        }

        System.out.println("Ditemukan " + hasil.size() + " dokumen:");
        for (int j=0; j<hasil.size();j++) {
            Document d = hasil.get(j);
            System.out.println("- " + d.getDocument());
        }
    }
    
    static void bagainDictionary(){
        LinkedListOrderedUnique<Term> daftar = index.getTermList();
        System.out.println("Jumlah Dictionary Yang Ada : ");
        System.out.println();
        
        for(int i=0; i< daftar.size();i++){
            Term t = daftar.get(i);
            System.out.println(t.getTerm()+"=>"+t.getDocumentList());
            
        }
    }

// Menu 3: menambahkan dokumen baru ke Inverted Index
static void tambahDokumen(Scanner sc, String path) throws IOException {

    System.out.print("Masukkan nama dokumen baru (contoh: doc1.txt): ");
    String namaFile = sc.nextLine().trim();

    File file = new File(path, namaFile);

    // Memeriksa apakah nama dokumen sudah digunakan
    if (file.exists()) {
        System.out.println("Dokumen sudah tersedia.");
        return;
    }

    // Memasukkan isi dokumen
    System.out.println("Masukkan isi dokumen:");
    String isi = sc.nextLine();

    if (isi.trim().equals("")) {
        System.out.println("Isi dokumen tidak boleh kosong.");
        return;
    }

    // Menyimpan dokumen baru ke folder dokumen
    Files.write(file.toPath(), isi.getBytes("UTF-8"));

    // Melakukan preprocessing
    List<String> terms = proses(isi);

    // Memasukkan term dan ID dokumen ke Inverted Index
    for (int i = 0; i < terms.size(); i++) {
        String term = terms.get(i);
        index.add(term, namaFile);
    }

    System.out.println("Dokumen berhasil ditambahkan ke Inverted Index.");
}

}