/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package id.ac.usd.ti.wawan.ir;

/**
 *
 * @author wawan
 */
public class InvertedIndexBasic {

    private LinkedListOrderedUnique<Term> termList;

    public InvertedIndexBasic() {
        termList = new LinkedListOrderedUnique<Term>();
    }

    public LinkedListOrderedUnique getTermList() {
        return termList;
    }

    public void add(String pTerm, String pDocument) {

        // cari pTerm dalam Term list
        Term vTerm = termList.get(new Term(pTerm));
        // Jika term belum ada
        if (vTerm == null) {
            // Buat simpul Term list
            Term oTerm = new Term(pTerm);
            // tambahkan simpul document ke documentList dari oTerm
            oTerm.addDocument(pDocument);
            // Tambahkan term object oTerm baru pertama ke termList;
            termList.addSort(oTerm);
        } // Jika term sudah ada
        else {
            // tambahkan simpul document ke documentList dari pTerm
            vTerm.addDocument(pDocument);
        }
    }

    // cek kata 
    public LinkedListOrderedUnique<Document> cekKata(String kata){
            Term t  = termList.get(new Term  (kata));// t tempat untuk menampung kata yanga da di termList.            
            if(t == null){
                return new LinkedListOrderedUnique<Document>();// linkedlish penyimpanan baru untuk document.
            }
            return t.getDocumentList();// mengambil daftar  dokumen t(  mengambil atau mengembalikan).
    }
    
    // untuk mencari 1 kata atau lebih. AND dan OR
    public LinkedListOrderedUnique<Document>mencari(String[]kata, boolean and){
        // Membuat LinkedList kosong untuk menampung hasil pencarian
        LinkedListOrderedUnique<Document> hasil = new LinkedListOrderedUnique<Document>();
        
        if (and ){
            // Mengambil semua dokumen yang mengandung kata kunci pertama
            for (Document d : cekKata(kata[0])){
                boolean adaDiSemua = true ;  // Menganggap dokumen mengandung semua kata kunci
                
                // Memeriksa kata kunci kedua dan seterusnya
                for (int i = 1; i < kata.length; i++){
                    // Memeriksa apakah dokumen yang sama juga mengandung
                // kata kunci yang sedang diperiksa
                    if (cekKata(kata[i]).get(d) == null){

                         // Jika dokumen tidak ditemukan,
                    // berarti dokumen tidak mengandung semua kata kunci
                           adaDiSemua = false;
                        
                    }
                }
                 // Jika dokumen mengandung semua kata kunci,
            // masukkan dokumen ke dalam daftar hasil pencarian
                if (adaDiSemua) hasil.add(d);
   
            }
        }else{
            // or dokument cukup membuat salah satu 
            for (String k : kata) { // Mengambil setiap kata kunci yang dimasukkan pengguna
                for (Document d : cekKata(k)) {  // Mengambil semua dokumen yang mengandung kata tersebut
                    hasil.addSort(d);  // Memasukkan dokumen ke hasil pencarian secara terurut
                // Jika dokumen sudah ada, tidak dimasukkan kembali
                }
            }
        }
        return hasil; // Mengembalikan daftar dokumen hasil pencarian
    }
    
    @Override
    public String toString(){
        return termList.toString();
    }

}
