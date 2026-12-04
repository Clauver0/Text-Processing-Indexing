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
        LinkedListOrderedUnique<Document> hasil = new LinkedListOrderedUnique<Document>();
        
        if (and ){
            for (Document d : cekKata(kata[0])){
                boolean adaDiSemua = true ;
                
                for (int i = 1; i < kata.length; i++){
                    if (cekKata(kata[i]).get(d) == null){
                           adaDiSemua = false;
                        
                    }
                }
                if (adaDiSemua) hasil.add(d);
   
            }
        }else{
            // or dokument cukup membuat salah satu 
            for (String k : kata) {
                for (Document d : cekKata(k)) {
                    hasil.addSort(d); // 
                }
            }
        }
        return hasil;
    }
    
    @Override
    public String toString(){
        return termList.toString();
    }

}
