/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progettostudenteclasse;

/**
 *
 * @author Tassi Francesco
 */

public class ClasseScolastica {
    private String nomeClasse;
    private Studente[] alunni;
    private int numStudentiInseriti;
    private int maxStudenti;
    
    public ClasseScolastica(String nomeClasse, int maxStudenti) {
        this.nomeClasse = nomeClasse;
        this.maxStudenti = maxStudenti;
        this.alunni = new Studente[this.maxStudenti];
        this.numStudentiInseriti = 0;
        
    }

    public boolean aggiungiStudente(Studente s) {
        
        if (numStudentiInseriti < maxStudenti){
            alunni[numStudentiInseriti] = s;
            numStudentiInseriti++;
            return true;
        }
        return false;
    }

    // TODO 4: Scrivi un metodo public Studente cercaMigliore() che scorre gli studenti inseriti
    // e restituisce l'oggetto Studente con la media più alta (usa il metodo calcolaMedia() di Studente).
    public Studente cercaMigliore(){
        double mediaMigliore = 0;
        int posStudente = -1;
        for (int i = 0; i < numStudentiInseriti; i++)
        {
            if (alunni[i].calcolaMedia() > mediaMigliore)
            {
                mediaMigliore = alunni[i].calcolaMedia();
                posStudente = i;
            }
        }
        if (posStudente != -1) return alunni[posStudente];
        return null;
    }
    // TODO 5: Crea dei metodi personali che pensi possano essere interessanti e testali
    public String toString(){
        
        String elencoAlunni="";
        for (int i = 0; i < this.numStudentiInseriti; i++) {
            elencoAlunni+=" \n"+alunni[i];
        }
      
        return "Nome classe: " + nomeClasse +"\n" + "Alunni caricati" + elencoAlunni;
    }
    
    
    public Studente[] elencoInsufficente(){
        Studente insufficenti[] = new Studente[this.maxStudenti];
        double mediaInsufficente = 5;
        int posStudente = -1;
        for (int i = 0; i < numStudentiInseriti; i++)
        {
            if (alunni[i].calcolaMedia() <= mediaInsufficente)
            {
                mediaInsufficente = alunni[i].calcolaMedia();
                posStudente = i;
            }
        }
        if (posStudente != -1) return alunni[posStudente];
        return null;
    }
}
