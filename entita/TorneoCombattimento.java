package entita;
//tipoCombattimento, premi, numeroPartecipanti
public class TorneoCombattimento extends Evento
{
    String tipoCombattimento;
    String premi;
    int numeroPartecipanti;
    
    public TorneoCombattimento(String nomeEvento, String location, String tipoCombattimento, String premi,
            int numeroPartecipanti) 
    {
        super(nomeEvento, location);
        this.tipoCombattimento = tipoCombattimento;
        this.premi = premi;
        this.numeroPartecipanti = numeroPartecipanti;
    }
    public String getTipoCombattimento() {
        return tipoCombattimento;
    }
    public void setTipoCombattimento(String tipoCombattimento) {
        this.tipoCombattimento = tipoCombattimento;
    }
    public String getPremi() {
        return premi;
    }
    public void setPremi(String premi) {
        this.premi = premi;
    }
    public int getNumeroPartecipanti() {
        return numeroPartecipanti;
    }
    public void setNumeroPartecipanti(int numeroPartecipanti) {
        this.numeroPartecipanti = numeroPartecipanti;
    }
    @Override
    public String ottieniDettagliEvento() {
        String dettagli = nomeEvento + "," + location;
        return dettagli;
    }
    @Override
    String gestisciInformazioniEvento() {
        // TODO Auto-generated method stub
        return null;
    }
    

}
