import java.util.concurrent.locks.ReentrantLock;

/**
 * @author DDDJ
 **/
public class TestLock {
    public static void main(String[] args) {


    TestLock2 testLock2 = new TestLock2();
    new Thread(testLock2).start();
    new Thread(testLock2).start();
    new Thread(testLock2).start();
}
}

class TestLock2 implements Runnable {
    int tickNums = 10;

    //定义lock锁
   private final ReentrantLock lock = new ReentrantLock();
    @Override
    public void run() {
        while (true) {
            lock.lock();//加锁
            try{
                if (tickNums > 0) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println(tickNums--);
                } else {
                    break;
                }
            }finally{
                lock.unlock();//解锁
            }

        }
    }
}
