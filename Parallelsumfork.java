import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class Parallelsumfork extends RecursiveTask<Long>{
    private int[] array;
    private int start;
    private int end;
    private final int LIMIT=3;


    public Parallelsumfork(int[] array, int start, int end){
        this.array = array;
        this.start = start;
        this.end = end;
        
    }
    public long run(){
        int mid= start + (end - start)/2;
        Parallelsumfork left = new Parallelsumfork( array, start, mid);
        Parallelsumfork right= new Parallelsumfork(array, mid+1, end);

        left.fork();
        long rightSide = right.compute();
        long leftSide = left.join();
        return leftSide + rightSide;
    }
    
    @Override
    protected  Long compute(){
        int length = end -start +1;
        long sum = 0;
        if(length< LIMIT){
            for (int i = start; i < end +1; i++) {
                sum+= array[i];
            }
            return sum;
        }
        else{
            return run();
        }
    }

    public static void main(String[] args){
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Parallelsumfork task= new Parallelsumfork(array, 0, array.length-1);
        long result = ForkJoinPool.commonPool().invoke(task);
        System.out.println("parallel sum: " + result);
    }
}