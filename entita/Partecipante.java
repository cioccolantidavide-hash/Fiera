package entita;
import java.util.ArrayList;
import java.util.List;

public class Partecipante
{
	private String nomePartecipante;
	private String tipoPartecipante;
	List<Evento> partecipazioni;

	public Partecipante(String nomePartecipante, String tipoPartecipante)
	{
		this.tipoPartecipante = tipoPartecipante;
		this.nomePartecipante = nomePartecipante;
		partecipazioni = new ArrayList<>();
	}
	public Partecipante(String nomePartecipante, String tipoPartecipante, List<Evento> partecipazioni)
	{
		this.tipoPartecipante = tipoPartecipante;
		this.nomePartecipante = nomePartecipante;
		this.partecipazioni = partecipazioni;
	}

	public String getNomePartecipante() {
		return nomePartecipante;
	}
	public String getTipoPartecipante() {
		return tipoPartecipante;
	}

	public void aggiungiPartecipazione(Evento evento)
	{
		if(evento == null) return;
		this.partecipazioni.add(evento);
	}
	public void rimuoviPartecipazione(Evento evento)
	{
		partecipazioni.remove(evento);
	}
	public boolean partecipa(Evento evento)
	{
		if(this.partecipazioni.contains(evento)) return true;
		else return false;
	}
			
}

 