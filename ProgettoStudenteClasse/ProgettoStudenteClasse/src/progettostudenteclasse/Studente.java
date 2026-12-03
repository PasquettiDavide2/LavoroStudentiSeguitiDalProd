
package progettostudenteclasse;

/**
 *
 * @author Tassi Francesco
 */
public class Studente {
    private String nome;
    private String cognome;
    private int numMaterie;
    private int[]votiFinali;

    public Studente(String nome, String cognome, int numMaterie) {
        this.nome = nome;
        this.cognome = cognome;
        this.numMaterie = numMaterie;
        this.votiFinali=new int[this.numMaterie];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public int getNumMaterie() {
        return numMaterie;
    }

    public void setNumMaterie(int numMaterie) {
        this.numMaterie = numMaterie;
    }

    public int[] getVotiFinali() {
        return votiFinali;
    }

    public void setVotiFinali(int[] votiFinali) {
        this.votiFinali = votiFinali;
    }

    @Override
    public String toString() {
        String elencoVoti="Voti Finali: ";
        for (int i = 0; i < this.numMaterie; i++) {
            elencoVoti+=" "+votiFinali[i];
        }
        return "nome=" + nome + ", cognome=" + cognome + elencoVoti;
    }
    /**
     * 
     * @param voto voto da caricare
     * @return 0 se array voti è pieno, 1 se caricamento effettuato, -1 se il voto non è nel range previsto
     */
    public int caricaVoto(int voto){
        int risultato=0;
        if(voto>1&&voto<=10){
            int i=0;
            while(i<this.numMaterie&&risultato==0){
                if(votiFinali[i]==0){
                    votiFinali[i]=voto;
                    risultato=1;
                }
                i++;
            }
        }
        else{
            risultato=-1;
        }
        return risultato;
    }
    public double calcolaMedia(){
        double media=0.0;
        int sommaVoti=0;
        int contaVoti=0;
        int i=0;
        while(i<this.numMaterie&&votiFinali[i]!=0){
            sommaVoti+=votiFinali[i];
            contaVoti++;
            i++;
        }
        if(contaVoti>0) media=(double)sommaVoti/contaVoti;
        return media;
    }
    
    
}
