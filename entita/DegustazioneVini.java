package entita;
//varietàVini, maestroCantiniere, regioneProvenienza
public class DegustazioneVini extends Evento
{
    String varietaVini;
    String maestroCantiniere;
    String regioneProveniena;
    
    public DegustazioneVini(String nomeEvento, String location, String varietaVini, String maestroCantiniere,
            String regioneProveniena) {
        super(nomeEvento, location);
        this.varietaVini = varietaVini;
        this.maestroCantiniere = maestroCantiniere;
        this.regioneProveniena = regioneProveniena;
    }

    public String getVarietaVini() {
        return varietaVini;
    }

    public void setVarietaVini(String varietaVini) {
        this.varietaVini = varietaVini;
    }

    public String getMaestroCantiniere() {
        return maestroCantiniere;
    }

    public void setMaestroCantiniere(String maestroCantiniere) {
        this.maestroCantiniere = maestroCantiniere;
    }

    public String getRegioneProveniena() {
        return regioneProveniena;
    }

    public void setRegioneProveniena(String regioneProveniena) {
        this.regioneProveniena = regioneProveniena;
    }

    @Override
    String gestisciInformazioniEvento() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String ottieniDettagliEvento() {
        String dettagli = nomeEvento + "," + location + ","+ maestroCantiniere;
        return dettagli;
    }

}
