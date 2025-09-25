import java.util.Scanner;

public class InserimentoValori implements Runnable {

    private final SemaforoBinario semaforo;
    private final Scanner in;

    public InserimentoValori(SemaforoBinario semaforo, Scanner in) {
        this.semaforo = semaforo;
        this.in = in;
    }

    @Override
    public void run() {

        semaforo.lock();

        System.out.println(Thread.currentThread().getName() + " inserisci un valore: ");
        String valore = in.nextLine();
        System.out.println(Thread.currentThread().getName() + " ha inserito: " + valore);

        semaforo.unlock();

    }
}

