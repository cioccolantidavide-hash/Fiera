package gestore;
import java.io.BufferedReader;
import java.io.FileReader;

import java.util.List;

import entita.DegustazioneVini;
import entita.Evento;
import entita.LaboratorioArtigianale;
import entita.Partecipante;
import entita.TorneoCombattimento;

public class lettoreFile 
{
    String fileName = "input.txt";
    List<Evento> listaEventi;
    List<Partecipante> listaPartecipanti;
    public void leggiTorneoCombattimento()
    {
        try(BufferedReader input = new BufferedReader(new FileReader(fileName)))
        {
            String riga;
            String[] rigaDivisa = new String[5];
            while((riga = input.readLine()).contains("#") == false)
            {
                rigaDivisa = riga.split(",");
                TorneoCombattimento obj = new TorneoCombattimento(rigaDivisa[0], rigaDivisa[1], 
                    rigaDivisa[2], rigaDivisa[3], Integer.parseInt(rigaDivisa[4]));
                listaEventi.add(obj);

            }
        }
        catch(Exception e)
        {
        }
    }
    public void leggiLaboratorioArtigianale()
    {
        try(BufferedReader input = new BufferedReader(new FileReader(fileName)))
        {
            String riga;
            String[] rigaDivisa = new String[5];
            while((riga = input.readLine()).contains("##") == false )
            {
            }
            while((riga = input.readLine()).contains("##") == false)
            {
                rigaDivisa = riga.split(",");
                LaboratorioArtigianale obj = new LaboratorioArtigianale(rigaDivisa[0], rigaDivisa[1], rigaDivisa[2],
                     rigaDivisa[3], rigaDivisa[4]);
                listaEventi.add(obj);
            }
            
        }
        catch (Exception e)
        {
            // TODO: handle exception
        }
    }
    public void leggiDegustazioneVini()
    {
        try(BufferedReader input = new BufferedReader(new FileReader(fileName)))
        {
            String riga;
            String[] rigaDivisa = new String[5];
            int separatori = 0;
            while(separatori < 2)
            {
                if((riga = input.readLine()).contains("##")) separatori++; 
            }
            while((riga = input.readLine()).contains("##") == false)
            {
                rigaDivisa = riga.split(",");
                DegustazioneVini obj = new DegustazioneVini(rigaDivisa[0], rigaDivisa[1], rigaDivisa[2],
                     rigaDivisa[3], rigaDivisa[4]);
                listaEventi.add(obj);
            }
            
        }
        catch (Exception e)
        {
            // TODO: handle exception
        }        
    }
    public void leggiSpettacoliRacconti()
    {
        try(BufferedReader input = new BufferedReader(new FileReader(fileName)))
        {
            String riga;
            String[] rigaDivisa = new String[5];
            int separatori = 0;
            while(separatori < 3)
            {
                if((riga = input.readLine()).contains("##")) separatori++; 
            }
            while((riga = input.readLine()).contains("##") == false)
            {
                rigaDivisa = riga.split(",");
                DegustazioneVini obj = new DegustazioneVini(rigaDivisa[0], rigaDivisa[1], rigaDivisa[2],
                     rigaDivisa[3], rigaDivisa[4]);
                listaEventi.add(obj);
            }
            
        }
        catch (Exception e)
        {
            // TODO: handle exception
        }
    }
    public void leggiPartecipanti()
    {
        try(BufferedReader input = new BufferedReader(new FileReader(fileName)))
        {
            String riga;
            String[] datiPartecipante = new String[2];
            String[] datiPartecipazioni = new String[2];
            int separatori = 0;
            while(separatori < 4)
            {
                if((riga = input.readLine()).contains("##")) separatori++; 
            }
            while((riga = input.readLine()) != null)
            {
                datiPartecipante = riga.substring(0, riga.indexOf("[")+1).split(",");
                datiPartecipazioni = riga.substring(riga.indexOf("[")+1, riga.indexOf("]")).split(",");
                for(int i=0; i<datiPartecipazioni.length; i++)
                {
                    datiPartecipazioni[i] = datiPartecipazioni[i].replace("\"", "").trim();
                }
                Partecipante obj = new Partecipante(datiPartecipante[0], datiPartecipante[1]);
                for(String nomeEvento : datiPartecipazioni)
                {
                    obj.aggiungiPartecipazione(listaEventi.stream()
                        .filter(l -> l.getNomeEvento().equals(nomeEvento)).findFirst().orElse(null));
                }
            }
            
        }
        catch (Exception e)
        {
            // TODO: handle exception
        }
    }
}
