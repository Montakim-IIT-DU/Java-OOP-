public class Singleton {
    // 1. Volatile keyword ensures visibility across threads
    private static volatile Singleton instance;

    // 2. Private constructor prevents instantiation from outside
    private Singleton() {
        System.out.println("Singleton instance created");
    }

    // 3. Global access point with double-checked locking
    public static Singleton getInstance() {
        if (instance == null) { // First check (no lock)
            synchronized (Singleton.class) {
                if (instance == null) { // Second check (with lock)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }
}

// ===== Main Class =====



