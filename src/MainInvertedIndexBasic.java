
import id.ac.usd.ti.wawan.ir.Term;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import id.ac.usd.ti.wawan.ir.InvertedIndexBasic;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author basis28
 */
public class MainInvertedIndexBasic {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        InvertedIndexBasic cobaList;
        
        cobaList = new InvertedIndexBasic();
        InvertedIndexBasic index = new InvertedIndexBasic();

        
        cobaList.add("hari", "doc1");
        cobaList.add("pada", "doc3");
        cobaList.add("hari", "doc2");
        cobaList.add("minggu", "doc2");
        cobaList.add("hari", "doc1");

        System.out.println(cobaList);
        System.out.println(cobaList);
        System.out.println(cobaList);

//        System.out.println("");
//        cobaList.searchTerm("pada hari minggu");

  
//         // 1. Bangun inverted index dari doc1.txt sampai doc12.txt
//         String folder = args.length > 0 ? args[0] : "Koleksi";

//         for (int i = 1; i <= 12; i++) {
//             String nama = "doc" + i + ".txt";
//            // Ganti baris path menjadi seperti ini (perhatikan double backslash \\)
// String path = "D:\\NetBeansProjects\\a\\Koleksi\\" + nama;  // sesuaikan kalau folder ada di dalam proyek

//             try {
//                 Scanner file = new Scanner(new File(path));
//                 while (file.hasNext()) {
//                     String kata = file.next().toLowerCase().replaceAll("[^a-z0-9]", "");
//                     if (!kata.isEmpty()) {
//                         index.add(kata, nama);
//                     }
//                 }
//                 file.close();
//             } catch (FileNotFoundException e) {
//                 System.out.println("File tidak ditemukan: " + path);
//             }
//         }
//         System.out.println("Index selesai dibuat.");

//         //TES 
//         System.out.println("\n=== TES OTOMATIS ===");
//         tes("cekKata(kembang)", index.cekKata("kembang").toString(),
//                 "doc1.txt doc3.txt doc5.txt doc6.txt");
//         tes("cekKata(xyz) kata tidak ada", index.cekKata("xyz").toString(), "");
//         tes("mencari 1 kata: kembang", index.mencari(new String[]{"kembang"}, true).toString(),
//                 "doc1.txt doc3.txt doc5.txt doc6.txt");
//         tes("mencari AND: kembang api", index.mencari(new String[]{"kembang", "api"}, true).toString(),
//                 "doc1.txt doc3.txt doc5.txt doc6.txt");
//         tes("mencari AND: kembang macet", index.mencari(new String[]{"kembang", "macet"}, true).toString(),
//                 "doc1.txt");
//         tes("mencari AND: semarang macet", index.mencari(new String[]{"semarang", "macet"}, true).toString(),
//                 "doc1.txt");
//         tes("mencari OR: kembang macet", index.mencari(new String[]{"kembang", "macet"}, false).toString(),
//                 "doc1.txt doc3.txt doc5.txt doc6.txt doc9.txt");
//         tes("mencari AND: kembang xyz", index.mencari(new String[]{"kembang", "xyz"}, true).toString(), "");
//         tes("mencari OR: kembang xyz", index.mencari(new String[]{"kembang", "xyz"}, false).toString(),
//                 "doc1.txt doc3.txt doc5.txt doc6.txt");

        // TES MANUAL
//        Scanner in = new Scanner(System.in);
//        while (true) {
//            System.out.print("\n[TES MANUAL] Masukkan kata (1 atau lebih, spasi) atau 'keluar': ");
//            String input = in.nextLine().toLowerCase().trim();
//            if (input.equals("keluar")) break;
//            String[] kata = input.split("\\s+");
//
//            System.out.print("AND atau OR? ketik and/or: ");
//            boolean and = in.nextLine().trim().equalsIgnoreCase("and");
//
//            System.out.println("Hasil: " + index.mencari(kata, and));
//        }
    }

    // Perbandingan pakai trim() di kedua sisi karena toString() dosen menyisakan spasi di akhir
    static void tes(String nama, String hasil, String diharapkan) {
        boolean ok = hasil.trim().equals(diharapkan.trim());
        System.out.println((ok ? "[BERHASIL] " : "[GAGAL]    ") + nama);
        if (!ok) {
            System.out.println("    hasil     : " + hasil);
            System.out.println("    diharapkan: " + diharapkan);
            
        }
    }
        
    
}
