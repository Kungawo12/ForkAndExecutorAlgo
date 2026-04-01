
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
public class Maximum extends RecursiveTask<Integer>{
    private int[] array;
    private int start;
    private int last;
    private final int limit=5;
    

    public Maximum(int[] array, int start, int last){
        this.array = array;
        this.start = start;
        this. last= last;
    }
    


    public int run(){
        int mid = start +(last -start)/2;

        Maximum left = new Maximum(array, start, mid);
        Maximum right = new Maximum(array, mid +1, last);
        left.fork();
        int rightMax = right.compute();
        int leftMax = left.join();

        return Math.max(leftMax, rightMax );
    }



    @Override
    protected Integer compute(){
        int length = last - start +1;
        if( length< limit){
            int max = array[start];
            for(int i=start; i<last +1; i++){
                if( array[i]> max){
                    max = array[i];
                }
            
            }
            return max;
        }
        else{
            return run();
        }
    }

    public static void main(String[] args) {
        int[] array = {3, 7, 1, 94, 4, 26, 2, 8, 5, 10, 0, 11,22};
        Maximum task = new Maximum(array, 0, array.length-1);
        int result = ForkJoinPool.commonPool().invoke(task);
        System.out.println("max= "+ result);
    }
    
}
