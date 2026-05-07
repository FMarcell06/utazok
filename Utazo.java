public class Utazo {
    private String nev;
    private String varos;
    private String ido;
    private String indulas;

    public Utazo(String line){
        String[] tomb = line.split(";");
        nev = tomb[0];
        varos = tomb[1];
        ido = tomb[2];
        indulas = tomb[3];
    }

    public String getNev() {
        return nev;
    }

    public String getVaros() {
        return varos;
    }

    public String getIdo() {
        return ido;
    }

    public String getIndulas() {
        return indulas;
    }

    @Override
    public String toString() {
        return String.format("%s (%s %s)",nev,ido,indulas);
    }
}
