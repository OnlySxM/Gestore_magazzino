public class Main {
    public static void main(String[] args) throws InterruptedException {
        GestoreMagazzino magazzino = new GestoreMagazzino();
        Meccanico meccanico = new Meccanico(magazzino);

        Cliente c1 = new Cliente(magazzino, new Moto("AB123CD", "Ducati Monster", "Marco"));
        Cliente c2 = new Cliente(magazzino, new Moto("EF456GH", "Yamaha MT-07", "Laura"));
        Cliente c3 = new Cliente(magazzino, new Moto("IJ789KL", "Honda Hornet", "Luca"));
        Cliente c4 = new Cliente(magazzino, new Moto("MN012OP", "Kawasaki Z900", "Giulia"));

        meccanico.start();
        c1.start();
        c2.start();
        c3.start();
        c4.start();

        c1.join();
        c2.join();
        c3.join();
        c4.join();

        magazzino.chiudiOfficina();
        meccanico.join();

        System.out.println("\n--- STORICO MOTO RIPARATE ---");
        for (Moto m : magazzino.getStoricoRiparazioni()) {
            System.out.println("- " + m);
        }
    }
}
