import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class SumCallable implements Callable {
    private int [] array;
    private int id;
    private int chunk;

    public SumCallable(int[] array, int id, int chunk){
        this.array = array;
        this.id = id;
        this.chunk = chunk;
    }

    public Long call(){
        long sum = 0;
        for (int i = id*chunk; i < (id+1)*chunk; i++) {
            sum += array[i];
        }
        return sum;
    }

    public static void main(String[] args) throws InterruptedException {
        int[] array =  {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        ExecutorService es = Executors.newFixedThreadPool(5);
        final int numTask = 10;
        Future[] futures = new Future[numTask];
        int chunk = array.length/numTask;
        for (int i = 0; i < numTask; i++) {
            futures[i] = es.submit(new SumCallable(array,i,chunk));
            }
        try{
            long total = 0;
            for(Future f: futures){
                total += (Long) f.get();
            }
            System.out.println("Sum = "+ total);
        }
        catch(ExecutionException e){
            e.printStackTrace();
        }
            es.shutdown();
            es.awaitTermination(5, TimeUnit.SECONDS);
        }
    }
    

