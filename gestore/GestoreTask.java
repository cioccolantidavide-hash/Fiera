package gestore;

import java.util.ArrayList;
import java.util.List;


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
        this.gestoreTorneoCombattimento = (GestoreEventi<TorneoCombattimento>) listaGestoreEventi.get(0);
        this.gestoreLaboratorioArtigianale = (GestoreEventi<LaboratorioArtigianale>) listaGestoreEventi.get(2);
        this.gestoreDegustazioneVini = (GestoreEventi<DegustazioneVini>) listaGestoreEventi.get(1);
        this.gestoreSpettacoloRacconti = (GestoreEventi<SpettacoloRacconti>) listaGestoreEventi.get(3);
        
    }
    public void task1()
    {
        System.out.println("##task1##");
        for(int i=0; i<gestoreTorneoCombattimento.getListaEventi().size(); i++)
        {
            System.out.println(gestoreTorneoCombattimento.getListaEventi().get(i).ottieniDettagliEvento());
        }
        for(int i=0; i<gestoreLaboratorioArtigianale.getListaEventi().size(); i++)
        {
            System.out.println(gestoreLaboratorioArtigianale.getListaEventi().get(i).ottieniDettagliEvento());
        }
        for(int i=0; i<gestoreDegustazioneVini.getListaEventi().size(); i++)
        {
            System.out.println(gestoreDegustazioneVini.getListaEventi().get(i).ottieniDettagliEvento());
        }
        for(int i=0; i<gestoreSpettacoloRacconti.getListaEventi().size(); i++)
        {
            System.out.println(gestoreSpettacoloRacconti.getListaEventi().get(i).ottieniDettagliEvento());
        }
    }
}
