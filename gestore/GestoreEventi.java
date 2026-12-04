package gestore;
//tiene lista e venti e partecipanti di quel tipo
//generaReport(), generaStatistiche(), gestisciSovrapposizioniEventi()
import java.util.*;

import entita.Evento;
import entita.Partecipante;
import interfaccia.Partecipabile;
public class GestoreEventi<T extends Evento & Partecipabile>
{
	private List<Evento> eventi;
	private List<Partecipante> partecipanti;

	public GestoreEventi()
	{
		this.eventi = new ArrayList<>();
		this.partecipanti = new ArrayList<>();
	}
	
	public List<Partecipante> ottieniPartecipanti(Evento evento)
	{
		return partecipanti.stream()
			.filter(p -> p.partecipa(evento)).toList();
	}

	public List<Evento> getListaEventi()
	{
		return this.eventi;
	}
	public void salvaEvento(T evento)
	{
		eventi.add(evento);
	}
	public void eliminaEvento(T evento)
	{
		eventi.remove(evento);
	}
	public boolean ricercaEvento(T evento)
	{
		return eventi.contains(evento);
	}
	public void salvaPartecipante(Partecipante partecipante)
	{
		partecipanti.add(partecipante);
	}
	public void eliminaPartecipante(Partecipante partecipante)
	{
		partecipanti.remove(partecipante);
	}


}
