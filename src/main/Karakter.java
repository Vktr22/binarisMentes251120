package main;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Karakter implements Serializable{
    private static final long serialVersionUID = 1L;

    private String nev;
    private String kaszt;
    private int szint;
    private List<Targy> felszereles;

    public Karakter(String nev, String kaszt, int szint) {
        this.nev = nev;
        this.kaszt = kaszt;
        this.szint = szint;
        felszereles = new ArrayList<>();
        felszereles.add(new Targy("kard"));
        felszereles.add(new Targy("pajzs"));
    }

    public void felvesz(Targy targy){
        felszereles.add(targy);
    }

    @Override
    public String toString() {
        String f = "\nFelszerelés:\n";
        for (Targy targy : felszereles) {
            f += targy.getLeiras() + "\n";
        }
        return "Karakter{" + "nev=" + nev + ", kaszt=" + kaszt + ", szint=" + szint + f + '}';
    }
    
    
    
    
}
