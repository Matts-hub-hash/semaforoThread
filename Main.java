//Realizzare un programma in Java che sincronizza 3 thread tramite un semaforo binario. Il programma si compone di 3 classi:
//
//1) Classe SemaforoBinario: contiene un attributo booleano denominato "locked"; fornisce metodi lock() e unlock() sincronizzati
// per bloccare / sbloccare l’accesso. Se il semaforo è già occupato (locked == true), un thread che chiama lock() viene messo in
// attesa con wait(); unlock(), invece, imposta il semaforo come libero (locked == false) e risveglia tutti i thread in attesa con
// notifyAll().
//
//Classe InserimentoValori (Runnable): ogni thread esegue questo task. Tenta di acquisire il semaforo, poi chiede all’utente di inserire
// un valore da tastiera e, quando quest'operazione è terminata, rilascia il semaforo.
//
//Classe Main: genera 3 thread a cui viene passato l'oggetto runnable della classe InserimentoValori e li avvia.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        final int NTHREADS = 7;

        SemaforoBinario semaforo = new SemaforoBinario();
        Scanner in = new Scanner(System.in);

        InserimentoValori[] iv = new InserimentoValori[NTHREADS];
        Thread[] threads = new Thread[NTHREADS];

        for (int i = 0; i < NTHREADS; i++) {
            iv[i] = new InserimentoValori(semaforo, in);
            threads[i] = new Thread(iv[i], "Thread " + (i + 1));
            threads[i].start();
        }

    }
}
