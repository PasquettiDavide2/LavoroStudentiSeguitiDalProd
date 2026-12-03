/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progettostudenteclasse;

/**
 *
 * @author Tassi Francesco
 */
public class TestClasseScolastica {
    
    public String generaMessaggioInserimento(boolean esito)
    {
        if (esito == true)
        {
            return "Studente aggiunto";
        }
        else
        {
            return "Studente non aggiunto";
        }
    }
    
    public String stampaStudenteMigliore(Studente sMigliore){
        if(sMigliore != null)return sMigliore.toString();
        return "Non ci sono alunni con voti caricati";
    }
    
    public void avvia(){
        boolean esito; 
        ClasseScolastica c = new ClasseScolastica("4C", 4);
        Studente s= new Studente("Mario","Rossi",4);
        Studente s1= new Studente("Luca","Bianchi",3);
        Studente s2= new Studente("Maria","Rossi",4);
        Studente s3= new Studente("Lucia","Bianchi",3);
        esito = c.aggiungiStudente(s);
        System.out.println(this.generaMessaggioInserimento(esito));
        esito = c.aggiungiStudente(s1);
        System.out.println(this.generaMessaggioInserimento(esito));
        esito = c.aggiungiStudente(s2);
        System.out.println(this.generaMessaggioInserimento(esito));
        esito = c.aggiungiStudente(s3);
        System.out.println(this.generaMessaggioInserimento(esito));
        s.caricaVoto(6);
        s.caricaVoto(3);
        s.caricaVoto(5);
        s.caricaVoto(8);
        s1.caricaVoto(4);
        s1.caricaVoto(6);
        s1.caricaVoto(11);
        s1.caricaVoto(7);
        s2.caricaVoto(5);
        s2.caricaVoto(6);
        s2.caricaVoto(5);
        s2.caricaVoto(5);
        s2.caricaVoto(5);
        s3.caricaVoto(8);
        s3.caricaVoto(6);
        s3.caricaVoto(5);
        s3.caricaVoto(6);
        System.out.println(c.toString());
        /*
        System.out.println(s.calcolaMedia());
        System.out.println(s1.calcolaMedia());
        System.out.println(s2.calcolaMedia());
        System.out.println(s3.calcolaMedia());*/
        Studente sMigliore = c.cercaMigliore();
        System.out.println("lo studente con la media migliore e : \n"+this.stampaStudenteMigliore(sMigliore));
    }
    
}
