package entita;
//narratore, durataSpettacolo, temiRacconti
public class SpettacoloRacconti extends Evento
{
   
    String narratore;
    String durataSpettacolo;
    String temiRacconti;
    
    public SpettacoloRacconti(String nomeEvento, String location, String narratore, String durataSpettacolo,
            String temiRacconti) {
        super(nomeEvento, location);
        this.narratore = narratore;
        this.durataSpettacolo = durataSpettacolo;
        this.temiRacconti = temiRacconti;
    }
    public String getNarratore() {
        return narratore;
    }
    public void setNarratore(String narratore) {
        this.narratore = narratore;
    }
    public String getDurataSpettacolo() {
        return durataSpettacolo;
    }
    public void setDurataSpettacolo(String durataSpettacolo) {
        this.durataSpettacolo = durataSpettacolo;
    }
    public String getTemiRacconti() {
        return temiRacconti;
    }
    public void setTemiRacconti(String temiRacconti) {
        this.temiRacconti = temiRacconti;
    }
   
     @Override
    String gestisciInformazioniEvento() {
        // TODO Auto-generated method stub
        return null;
    }
    @Override
    public String ottieniDettagliEvento() {
        String dettagli = nomeEvento + "," + location +  "," + narratore;
        return dettagli;
    }
}
