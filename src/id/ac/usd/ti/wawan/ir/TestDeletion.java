/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.usd.ti.wawan.ir;

/**
 *
 * @author macbook
 */
public class TestDeletion {

    public static void main(String[] args) {

        LinkedListOrderedUnique<Document> list =
                new LinkedListOrderedUnique<Document>();

        // Menambahkan dokumen
        list.addSort(new Document("doc1"));
        list.addSort(new Document("doc2"));
        list.addSort(new Document("doc3"));
        list.addSort(new Document("doc4"));

        System.out.println("=== PENGUJIAN DELETION ===");

        System.out.println("\nSebelum penghapusan:");
        System.out.println(list);

        // Menghapus dokumen pertama
        boolean hasil = list.delete(new Document("doc1"));

        System.out.println("\nMenghapus doc1: " + hasil);
        System.out.println("Setelah penghapusan:");
        System.out.println(list);

        // Menghapus dokumen tengah
        hasil = list.delete(new Document("doc3"));

        System.out.println("\nMenghapus doc3: " + hasil);
        System.out.println("Setelah penghapusan:");
        System.out.println(list);

        // Menghapus dokumen terakhir
        hasil = list.delete(new Document("doc4"));

        System.out.println("\nMenghapus doc4: " + hasil);
        System.out.println("Setelah penghapusan:");
        System.out.println(list);

        // Menghapus dokumen yang tidak tersedia
        hasil = list.delete(new Document("doc5"));

        System.out.println("\nMenghapus doc5: " + hasil);
        System.out.println("Kondisi akhir:");
        System.out.println(list);
    }
}
