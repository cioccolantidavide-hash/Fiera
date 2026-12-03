package entita;
import java.util.List;

import gestore.GestoreEventi;
import interfaccia.Partecipabile;

public abstract class Evento implements Partecipabile{
	protected  String nomeEvento;
	protected  String location;

	public Evento(String nomeEvento, String location)
	{
		this.nomeEvento = nomeEvento;
		this.location = location;
	}
	public String getNomeEvento()
	{
		return this.nomeEvento;
	}
	abstract String gestisciInformazioniEvento();
	public abstract String ottieniDettagliEvento();


	@Override 
	public void aggiungiPartecipante(Partecipante partecipante)
	{
		partecipante.aggiungiPartecipazione(this);
	}
	@Override
	public void rimuoviPartecipante(Partecipante partecipante)
	{
		partecipante.rimuoviPartecipazione(this);
	}
	@Override
	public List<Partecipante> ottieniPartecipanti(GestoreEventi<? extends Partecipabile> gestore)
	{
		return gestore.ottieniPartecipanti(this);
	}
	
	
}
