package entita;
//tipoArtigianato, livelloDifficoltà, maestroArtigiano
public class LaboratorioArtigianale extends Evento 
{
    String tipoArtigianato;
    String livelloDifficolta;
    String maestroArtigiano;
    
    public LaboratorioArtigianale(String nomeEvento, String location, String tipoArtigianato, String livelloDifficolta,
            String maestroArtigiano) {
        super(nomeEvento, location);
        this.tipoArtigianato = tipoArtigianato;
        this.livelloDifficolta = livelloDifficolta;
        this.maestroArtigiano = maestroArtigiano;
    }

    public String getTipoArtigianato() {
        return tipoArtigianato;
    }

    public void setTipoArtigianato(String tipoArtigianato) {
        this.tipoArtigianato = tipoArtigianato;
    }

    public String getLivelloDifficolta() {
        return livelloDifficolta;
    }

    public void setLivelloDifficolta(String livelloDifficolta) {
        this.livelloDifficolta = livelloDifficolta;
    }

    public String getMaestroArtigiano() {
        return maestroArtigiano;
    }

    public void setMaestroArtigiano(String maestroArtigiano) {
        this.maestroArtigiano = maestroArtigiano;
    }


    @Override
    String gestisciInformazioniEvento() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String ottieniDettagliEvento() {
        String dettagli = nomeEvento + "," + location + "," +maestroArtigiano;
        return dettagli;
        
    }

}
