import java.util.ArrayList;
import java.util.List;

public class GestoreMagazzino {
    private Moto motoInRiparazione = null;
    private final List<Moto> storicoRiparazioni = new ArrayList<>();
    private boolean officinaAperta = true;

    public synchronized void portaMoto(Moto moto) throws InterruptedException {
        while (motoInRiparazione != null) {
            System.out.println("[ATTESA] " + moto + " aspetta che si liberi il posto...");
            wait();
        }

        motoInRiparazione = moto;
        System.out.println("[INGRESSO] Il cliente ha lasciato la moto: " + moto);
        
        notifyAll();
    }

    public synchronized Moto prendiMotoDaRiparare() throws InterruptedException {
        while (motoInRiparazione == null && officinaAperta) {
            System.out.println("[MECCANICO] Magazzino vuoto, in attesa di clienti...");
            wait();
        }

        if (motoInRiparazione == null && !officinaAperta) {
            return null;
        }

        return motoInRiparazione;
    }

    public synchronized void completaRiparazione() {
        if (motoInRiparazione != null) {
            System.out.println("[COMPLETATA] Riparazione terminata per: " + motoInRiparazione);
            storicoRiparazioni.add(motoInRiparazione);
            motoInRiparazione = null;
            
            notifyAll();
        }
    }

    public synchronized void chiudiOfficina() {
        this.officinaAperta = false;
        notifyAll();
    }

    public synchronized List<Moto> getStoricoRiparazioni() {
        return new ArrayList<>(storicoRiparazioni);
    }
}
