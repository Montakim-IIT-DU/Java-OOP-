public static void main(String[] args) {
    // Task for multiple threads to get Singleton instance
    Runnable task = () -> {
        Singleton singleton = Singleton.getInstance();
        System.out.println("Instance hash: " + singleton.hashCode());
        singleton.showMessage();
    };

    // Create and start multiple threads
    Thread t1 = new Thread(task);
    Thread t2 = new Thread(task);
    Thread t3 = new Thread(task);
    Thread t4 = new Thread(task);
    Thread t5 = new Thread(task);

    t1.start();
    t2.start();
    t3.start();
    t4.start();
    t5.start();
}

