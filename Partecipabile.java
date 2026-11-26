import java.util.List;
public interface Partecipabile
{
	public void aggiungiPartecipante(Partecipante partecipante);
	public void rimuoviPartecipante(Partecipante partecipante);
	public List<Partecipante> ottieniPartecipanti(GestoreEventi<? extends Partecipabile> gestore);


}
