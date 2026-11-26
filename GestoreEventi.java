//tiene lista e venti e partecipanti di quel tipo
//generaReport(), generaStatistiche(), gestisciSovrapposizioniEventi()
import java.util.*;
public class GestoreEventi<T extends Evento & Partecipabile>
{
	private List<Evento> eventi;
	private List<Partecipante> partecipanti;
	
	public List<Partecipante> ottieniPartecipanti(Evento evento)
	{
		return partecipanti.stream()
			.filter(p -> p.partecipa(evento)).toList();
	}
}
