import java.util.ArrayList;
import java.util.List;

public class Cittadino extends Utente {
    private final List<Segnalazione> segnalazioniInviate = new ArrayList<>();
    private final List<TrattoStradale> trattiDiInteresse = new ArrayList<>();

    public Cittadino(String nome, String email, String password) {
        super(nome, email, password);
    }

    public Segnalazione inviaSegnalazione(String id, Categoria categoria, String descrizione, TrattoStradale tratto) {
        Segnalazione s = new Segnalazione(id, categoria, descrizione, tratto, this);
        segnalazioniInviate.add(s);
        return s;
    }

    public void aggiungiTrattoDiInteresse(TrattoStradale t) { trattiDiInteresse.add(t); }
    public boolean isInteressatoA(TrattoStradale t) { return trattiDiInteresse.contains(t); }
    public List<Segnalazione> getSegnalazioniInviate() { return List.copyOf(segnalazioniInviate); }
}
