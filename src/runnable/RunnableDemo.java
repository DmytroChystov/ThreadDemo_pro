public class RunnableDemo {
    public static void main(String[] args) {
        Thread thread1 = new Thread(new TaskProcessor("Data-Processing", 5));
        thread1.start();

        Thread thread2 = new Thread(
                new TaskProcessor("File-Upload", 3),
                "Upload-Thread"
        );
        thread2.start();
    }
}
