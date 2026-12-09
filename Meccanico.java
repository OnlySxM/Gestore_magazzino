public class Meccanico extends Thread {
    private final GestoreMagazzino magazzino;

    public Meccanico(GestoreMagazzino magazzino) {
        this.magazzino = magazzino;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Moto moto = magazzino.prendiMotoDaRiparare();
                
                if (moto == null) {
                    System.out.println("[MECCANICO] Giornata finita, vado a casa!");
                    break;
                }

                System.out.println("[LAVORO] Il meccanico sta riparando: " + moto);
                Thread.sleep(2000);

                magazzino.completaRiparazione();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
