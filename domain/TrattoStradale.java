
import java.time.LocalDateTime;

public class TrattoStradale {
    private final String id;
    private final String nome;
    private final String posizione;
    private final String riferimentoOsm;
    private boolean monitorato;
    private StatoViabilita stato = StatoViabilita.REGOLARE;
    private String motivazioneStato;
    private LocalDateTime dataAggiornamentoStato;

    public TrattoStradale(String id, String nome, String posizione, String riferimentoOsm) {
        this.id = id;
        this.nome = nome;
        this.posizione = posizione;
        this.riferimentoOsm = riferimentoOsm;
    }

    public void cambiaStato(StatoViabilita nuovo, String motivazione) {
        if (nuovo == stato) {
            throw new IllegalArgumentException("Lo stato scelto coincide con quello attuale");
        }
        this.stato = nuovo;
        this.motivazioneStato = motivazione;
        this.dataAggiornamentoStato = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getPosizione() { return posizione; }
    public String getRiferimentoOsm() { return riferimentoOsm; }
    public boolean isMonitorato() { return monitorato; }
    public void setMonitorato(boolean monitorato) { this.monitorato = monitorato; }
    public StatoViabilita getStato() { return stato; }
    public String getMotivazioneStato() { return motivazioneStato; }
    public LocalDateTime getDataAggiornamentoStato() { return dataAggiornamentoStato; }
}