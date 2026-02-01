public class LambdaThreadDemo {
    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 7; i++) {
                System.out.println("Lambda task: " + i);
                try {
                    Thread.sleep(400);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        thread1.start();


        String message = "Hello from Lambda";
        Thread thread2 = new Thread(() -> {
            System.out.println("Processing:" + message);

        }, "Lambda-Worker");

        thread2.start();
    }
}
