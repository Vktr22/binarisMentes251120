
package modell;
import java.util.List;
import java.util.Random;



public class JatekterModell {
    private static int gombokSzama =3;
    private static List<String>[] feliratok;
    private final JatekterModell[] gombok = new JatekterModell[gombokSzama];
    
    public JatekterModell(){
        feliratok[0].add("H");
        feliratok[1].add("-");
        feliratok[2].add("V");
        feliratok[3].add("");
        for (int i = 0; i < gombokSzama; i++) {
            
            Random rnd = new Random();
            int seged;
            seged
            
            gombok[i] = new LampaModell();
        }
        

    }
    
    
    
}
