/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progettostudenteclasse;

/**
 *
 * @author Tassi Francesco
 */
public class Test {
    
    public String generaMessaggioCaricamento(int codice){
        if(codice==0){
            return "Array voti pieno";
        }
        else if(codice==1){
            return "Voto caricato";
        }
        else return "Voto non valido";
    }
    public String generaMessaggioMedia(double media, Studente s){
        if(media==0.0){
            return " Lo Studente "+s.getNome()+" "+s.getCognome()+ " non ha voti caricati";
        }
        
        else return " Lo Studente "+s.getNome()+" "+s.getCognome()+ " ha media "+media;
    }
    public void avvia(){
        int risultatoCaricamento;
        Studente s= new Studente("Mario","Rossi",4);
        Studente s1= new Studente("Luca","Bianchi",3);
        risultatoCaricamento=s.caricaVoto(8);
        System.out.println(generaMessaggioCaricamento( risultatoCaricamento));
        risultatoCaricamento=s.caricaVoto(18);
        System.out.println(generaMessaggioCaricamento( risultatoCaricamento));
        risultatoCaricamento=s.caricaVoto(7);
        System.out.println(generaMessaggioCaricamento( risultatoCaricamento));
        risultatoCaricamento=s.caricaVoto(7);
        System.out.println(generaMessaggioCaricamento( risultatoCaricamento));
        risultatoCaricamento=s.caricaVoto(7);
        System.out.println(generaMessaggioCaricamento( risultatoCaricamento));
        risultatoCaricamento=s.caricaVoto(7);
        System.out.println(generaMessaggioCaricamento( risultatoCaricamento));
        double media=s.calcolaMedia();
        System.out.println(""+generaMessaggioMedia(media,s));
        System.out.println(""+s.toString());
        media=s1.calcolaMedia();
        System.out.println(""+generaMessaggioMedia(media,s1));
    }
}
