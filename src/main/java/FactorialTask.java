import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {

    private final long n;

    FactorialTask(long n) {
        this.n = n;
    }

    @Override
    protected Long compute() {
        if (n == 0 || n == 1) {
            return n;
        }
        ForkJoinTask<Long> task = new FactorialTask(n - 1);
        task.fork();

        return n  * task.join();
    }
}
