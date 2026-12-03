
import id.ac.usd.ti.wawan.Preprocessing;
import static id.ac.usd.ti.wawan.Preprocessing.loadDocument;
import id.ac.usd.ti.wawan.ir.Document;
import java.io.IOException;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class MainPreprocessTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException, Exception {
        Document doc = Preprocessing.loadDocument("dokumen/doc1.txt");
        List<String> tokens = Preprocessing.tokenize(doc);
        List<String> bersih = Preprocessing.removeStopwords(tokens);
        List<String> hasil  = Preprocessing.stemming(bersih);
        
        System.out.println("hasil stopword removal");
        System.out.println(bersih);
        System.out.println("hasil stemming");
        System.out.println(hasil);
    }
    
}
