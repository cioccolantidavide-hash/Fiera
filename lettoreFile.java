import java.io.BufferedReader;
import java.io.FileReader;

import java.util.List;
import entita.Evento;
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
}
