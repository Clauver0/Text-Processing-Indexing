package id.ac.usd.ti.wawan;
import id.ac.usd.ti.wawan.ir.Document;
import java.io.BufferedReader;
import org.apache.lucene.analysis.CharArraySet;
import org.apache.lucene.analysis.id.IndonesianAnalyzer;
import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.analysis.tokenattributes.CharTermAttribute;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import jsastrawi.morphology.Lemmatizer;


public class Preprocessing {

    public static List<String> tokenize(String text) throws IOException {
        List<String> tokens = new ArrayList<>();

        try (Analyzer analyzer = new StandardAnalyzer();
            TokenStream stream = analyzer.tokenStream("field", text)) {

            CharTermAttribute termAttr = stream.addAttribute(CharTermAttribute.class);
            stream.reset();
            while (stream.incrementToken()) {
                tokens.add(termAttr.toString());
            }
            stream.end();
        }
        return tokens;
    }

    public static List<String> removeStopwords(List<String> tokens) {
        CharArraySet stopSet = IndonesianAnalyzer.getDefaultStopSet();
        List<String> result = new ArrayList<>();

        for (String token : tokens) {
            if (!stopSet.contains(token.toLowerCase())) {
                result.add(token);
            }
        }
        return result;
    }
    public static Document loadDocument(String filePath) throws IOException {
    Path path = Paths.get(filePath);
    String isi = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
    return new Document(isi);
}
    public static List<String> tokenize(Document doc) throws IOException {
    return tokenize(doc.getDocument());
}
    
    private static stemmer stemmerObj;

public static List<String> stemming(List<String> tokens) throws Exception {
    if (stemmerObj == null) {
        stemmerObj = new stemmer();
        stemmerObj.isiKamus();
    }
    List<String> result = new ArrayList<>();
    for (String token : tokens) {
        result.add(stemmerObj.stem(token));
    }
    return result;
}
    
    
    
}

class stemmer {
      private final Set<String> kamus = new HashSet<>();

    // Urutan penting: aturan luluh (ada huruf pengganti) ditaruh SEBELUM aturan umum
    private static final String[][] awal = {
        {"",""},
        {"memper",""}, {"diper",""}, {"menge",""}, {"penge",""},
        {"meny","s"}, {"meng","k"}, {"mem","p"}, {"men","t"},
        {"peny","s"}, {"peng","k"}, {"pem","p"}, {"pen","t"},
        {"meny",""}, {"meng",""}, {"mem",""}, {"men",""}, {"me",""},
        {"peny",""}, {"peng",""}, {"pem",""}, {"pen",""}, {"per",""}, {"pe",""},
        {"ber",""}, {"be",""}, {"ter",""}, {"te",""}, {"di",""}, {"ke",""}, {"se",""}
    };
    private static final String[] akhir = {"", "kan", "lah", "kah", "an", "tah", "pun", "nya", "mu", "ku", "i"};

    public void isiKamus() throws Exception {
        InputStream in = Lemmatizer.class.getResourceAsStream("/root-words.txt");
        if (in == null) {
            throw new Exception("root-words.txt tidak ditemukan. Pastikan JAR JSastrawi ada di Libraries.");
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




