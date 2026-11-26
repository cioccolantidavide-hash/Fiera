import java.util.List;
public interface Partecipabile
{
	public void aggiungiPartecipante();
	public void rimuoviPartecipante();
	public Evento ottieniPartecipanti();
	List<Partecipante> ottieniPartecipanti(GestoreEventi<? extends Partecipabile> gestore);


}
