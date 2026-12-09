public class Cliente extends Thread {
    private final GestoreMagazzino magazzino;
    private final Moto moto;

    public Cliente(GestoreMagazzino magazzino, Moto moto) {
        this.magazzino = magazzino;
        this.moto = moto;
    }

    @Override
    public void run() {
        try {
            Thread.sleep((long) (Math.random() * 1500));
            magazzino.portaMoto(moto);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
