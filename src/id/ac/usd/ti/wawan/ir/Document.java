
package id.ac.usd.ti.wawan.ir;
public class Document implements Comparable<Document> {

// Menyimpan isi/teks dokumen
    protected String document;
//    protected int frequency;

// Constructor kosong, membuat objek Document tanpa isi
    public Document() {
    }

    // Constructor dengan parameter, langsung mengisi teks dokumen
    public Document(String inDocument) {
        document = inDocument;
//        frequency = 1;
    }

// Mengambil isi teks dokumen
    public String getDocument() {
        return document;
    }


    // Membandingkan dua dokumen berdasarkan urutan abjad teksnya.
    public int compareTo(Document o) {
        return document.compareTo(o.document);
    }

 // Mengubah objek menjadi String, yang dikembalikan adalah isi teks dokumennya
    public String toString() {
        return document;
    }
//    public int getFrequency() {
//        return frequency;
//    }
}



