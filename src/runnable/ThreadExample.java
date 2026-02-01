public class ThreadExample {
    public static void main(String[] args) {
        System.out.println("Main thread started!");

        MyTread thread1 = new MyTread("Thread-1");
        MyTread thread2 = new MyTread("Thread-2");

        thread1.start();
        thread2.start();

        System.out.println("Main thread finished!");
    }
}
