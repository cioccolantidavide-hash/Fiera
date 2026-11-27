package interfaccia;
import java.util.List;

import entita.Partecipante;
import gestore.GestoreEventi;
public interface Partecipabile
{
	public void aggiungiPartecipante(Partecipante partecipante);
	public void rimuoviPartecipante(Partecipante partecipante);
	public List<Partecipante> ottieniPartecipanti(GestoreEventi<? extends Partecipabile> gestore);


}
