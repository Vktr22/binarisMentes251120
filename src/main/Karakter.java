package main;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Karakter implements Serializable{
    private static final long serialVersionUID = 3L;
    private transient int pontok;
    
    //3 max 4 paraméternek kell lennie alapból a konstruktorba, NEM minden adattagot kell bele rakni!!! azokhoz külön osztály kell
    
    private transient UUID id;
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
        //this.id = UUID.randomUUID();
        setId();
        this.pontok = 78;
    }
    
    public void setId(){
        this.id = UUID.randomUUID();        //singletomn valami Date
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
        String str = 
            "Karakter{" +
            "id=" + id +
            ", nev='" + nev + '\'' +
            ", kaszt='" + kaszt + '\'' +
            ", szint=" + szint + '\'' +
            ", pontok=" + pontok +
            f +
            '}';

        return str;
    }
    
    String getId(){
        return id.toString();
    }
    
    
    
    
}
