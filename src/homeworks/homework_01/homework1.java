package homeworks.homework_01;

public class homework1 {
    static long sum1 = 0;
    static long sum2 = 0;

    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();

        long secSum = 0;
        for (int i = 1; i <= 1000000; i++) {
            secSum += i;
        }

        long bullStart = System.currentTimeMillis();

        System.out.println("Сумма = " + startTime);
        System.out.println("Время = " + (bullStart - startTime) + "ms");
        System.out.println();



        //  2 Потока
        long startParallel = System.currentTimeMillis();

        Thread thread1 = new Thread(() -> {
            for (int i = 1; i <= 500000; i++) {
                sum1 += i;
            }
        }
        );

        Thread thread2 = new Thread(() -> {
            for (int i = 500001; i <= 1000000; i++) {
                sum2 += i;
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        long mitSum = sum1 + sum2;
        long oneSum = System.currentTimeMillis();

        System.out.println();
        System.out.println("Сумма = " + mitSum);
        System.out.println("Время = " + (oneSum - startParallel) + "ms");
    }

}
