package gestore;

import java.util.ArrayList;
import java.util.List;

import javax.crypto.AEADBadTagException;

import entita.DegustazioneVini;
import entita.Evento;
import entita.LaboratorioArtigianale;
import entita.SpettacoloRacconti;
import entita.TorneoCombattimento;

public class GestoreTask
{
    LettoreFile lettoreFile = new LettoreFile();
    GestoreEventi<TorneoCombattimento> gestoreTorneoCombattimento;
    GestoreEventi<LaboratorioArtigianale> gestoreLaboratorioArtigianale;
    GestoreEventi<DegustazioneVini> gestoreDegustazioneVini;
    GestoreEventi<SpettacoloRacconti> gestoreSpettacoloRacconti;
    public void assegnaDati()
    {
        List<GestoreEventi<? extends Evento>> listaGestoreEventi = lettoreFile.getGestori();
        
    }
}
