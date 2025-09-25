import java.util.Scanner;

public class InserimentoValori implements Runnable {

    private final SemaforoBinario semaforo;
    private final Scanner scanner;

    public InserimentoValori(SemaforoBinario semaforo, Scanner scanner) {
        this.semaforo = semaforo;
        this.scanner = scanner;
    }

    @Override
    public void run() {

        semaforo.lock();

        System.out.println(Thread.currentThread().getName() + " inserisci un valore: ");
        String valore = scanner.nextLine();
        System.out.println(Thread.currentThread().getName() + " ha inserito: " + valore);

        semaforo.unlock();

    }
}
