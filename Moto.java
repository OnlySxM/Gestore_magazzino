public class Moto {
    private String targa;
    private String modello;
    private String proprietario;

    public Moto(String targa, String modello, String proprietario) {
        this.targa = targa;
        this.modello = modello;
        this.proprietario = proprietario;
    }

    @Override
    public String toString() {
        return modello + " [" + targa + "] di " + proprietario;
    }
}
