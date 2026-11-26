//tiene lista e venti e partecipanti di quel tipo
import java.util.*;
public class GestoreEventi<T extends Evento & Partecipabile>
{
	private List<Evento> eventi;
	private List<Partecipante> partecipanti;
	
	public List<Partecipante> ottieniPartecipanti(Evento evento)
	{
		return partecipanti.stream()
			.filter(partecipante -> partecipanti)
	}
}
