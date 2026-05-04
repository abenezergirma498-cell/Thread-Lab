import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class CarQueue {
    private Queue<Integer> queue;
    private Random random;
    
    public CarQueue() {
        queue = new LinkedList<>();
        random = new Random();
        
        // Add 5-6 random directions to start
        for (int i = 0; i < 6; i++) {
            queue.add(random.nextInt(4));
        }
    }
    
    /**
     * Adds 0,1,2 or 3 to queue
     * 0 = up
     * 1 = down
     * 2 = right
     * 3 = left
     */
    public void addToQueue() {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {
                    while (true) {
                        int direction = random.nextInt(4);
                        synchronized (queue) {
                            queue.add(direction);
                        }
                        Thread.sleep(500); // Sleep for half a second
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        
        Thread thread = new Thread(runnable);
        thread.start();
    }
    
    public Integer deleteQueue() {
        synchronized (queue) {
            return queue.poll();
        }
    }
}