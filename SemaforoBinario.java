public class SemaforoBinario {

    private boolean locked = false;

    public void lock() {
        synchronized (this) {
            while (locked) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            locked = true;
        }
    }

    public void unlock() {
        synchronized (this) {
            locked = false;
            notifyAll();
        }
    }

}

