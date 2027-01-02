import java.time.LocalDateTime;

public class Segnalazione {
    private final String id;
    private final Categoria categoria;
    private final String descrizione;
    private final LocalDateTime dataOraInvio = LocalDateTime.now();
    private StatoSegnalazione stato = StatoSegnalazione.INVIATA;
    private String motivazioneRespingimento;
    private LocalDateTime dataUltimoAggiornamento = dataOraInvio;
    private final TrattoStradale tratto;
    private final Cittadino autore;

    public Segnalazione(String id, Categoria categoria, String descrizione,
                        TrattoStradale tratto, Cittadino autore) {
        this.id = id;
        this.categoria = categoria;
        this.descrizione = descrizione;
        this.tratto = tratto;
        this.autore = autore;
    }

    public boolean isAttiva() {
        return stato == StatoSegnalazione.INVIATA || stato == StatoSegnalazione.IN_VERIFICA;
    }

    public String getId() { return id; }
    public Categoria getCategoria() { return categoria; }
    public String getDescrizione() { return descrizione; }
    public StatoSegnalazione getStato() { return stato; }
    public TrattoStradale getTratto() { return tratto; }
    public Cittadino getAutore() { return autore; }
    public LocalDateTime getDataOraInvio() { return dataOraInvio; }
}