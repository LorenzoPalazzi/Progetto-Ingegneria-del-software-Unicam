import java.time.LocalDateTime;

public class Intervento {
    private final String id;
    private final Categoria tipologiaCriticita;
    private final String descrizioneOperativa;
    private final Priorita priorita;
    private StatoIntervento stato = StatoIntervento.PROGRAMMATO;
    private final LocalDateTime dataApertura = LocalDateTime.now();
    private LocalDateTime dataAssegnazione;
    private LocalDateTime dataUltimoAggiornamento = dataApertura;
    private final TrattoStradale tratto;

    public Intervento(String id, Categoria tipologiaCriticita, String descrizioneOperativa,
                      Priorita priorita, TrattoStradale tratto) {
        this.id = id;
        this.tipologiaCriticita = tipologiaCriticita;
        this.descrizioneOperativa = descrizioneOperativa;
        this.priorita = priorita;
        this.tratto = tratto;
    }

    public boolean isAttivo() { return stato != StatoIntervento.COMPLETATO; }

    public String getId() { return id; }
    public Categoria getTipologiaCriticita() { return tipologiaCriticita; }
    public String getDescrizioneOperativa() { return descrizioneOperativa; }
    public Priorita getPriorita() { return priorita; }
    public StatoIntervento getStato() { return stato; }
    public TrattoStradale getTratto() { return tratto; }
}