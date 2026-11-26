import java.util.List;

public abstract class Evento implements Partecipabile{
	private String nomeEvento;
	private String location;

	abstract String gestisciInformazioniEvento();
	abstract String ottieniDettagliEvento();

	@Override 
	public void aggiungiPartecipante()
	{
		Evento.aggiungiPartecipante(this);
	}
	@Override
	public void rimuoviPartecipante()
	{

	}
	@Override
	public Evento ottieniPartecipanti()
	{

	}
	@Override
	List<Partecipante> ottieniPartecipanti(GestoreEventi<? extends Partecipabile> gestore)
	{

	}
	
	
}
