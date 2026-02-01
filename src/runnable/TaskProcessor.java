import java.util.TreeMap;

public class TaskProcessor implements Runnable{
    private String taskName;
    private int iterations;

    public TaskProcessor(String taskName, int iterations) {
        this.taskName = taskName;
        this.iterations = iterations;

    }

    @Override
    public void run() {
        System.out.println(taskName + "started on thread:" + Thread.currentThread().getName());

        for (int i = 0; i <= iterations; i++) {
            System.out.println(taskName + " - iteration " + i);

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(taskName + " was interrupted");
                return;
            }
        }

        System.out.println();
    }
}
