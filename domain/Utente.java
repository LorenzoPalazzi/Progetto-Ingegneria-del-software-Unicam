public class Utente {
    private String nome;
    private String email;
    private String password;
    private boolean attivo = true;

    protected Utente(String nome, String email, String password) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome non può essere vuoto");
        }
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email non può essere vuota");
        }
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password non può essere vuota");
        }
        this.nome = nome;
        this.email = email;
        this.password = password;
    }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public boolean isAttivo() { return attivo; }
    public void setAttivo(boolean attivo) { this.attivo = attivo; }

    @Override
    public String toString() { return nome; }
}