/**
 * @author DDDJ
 **/
//不安全的买票
public class UnsafeBuyTicket {
    public static void main(String[] args) {
        BuyTicket station = new BuyTicket();
        new Thread(station,"张三").start();
        new Thread(station,"李四").start();
        new Thread(station,"王五").start();

    }
}

class BuyTicket implements Runnable{
    //票
    private int ticketNums = 10;
    boolean flag =true;//外部停止方式
    @Override
    public void run() {
        //买票
        while (flag){
            try {
                buy();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    //synchronized，变成同步方法
    private synchronized void buy() throws InterruptedException {
        //判断是否有票
        if (ticketNums<=0){
            flag = false;
            return;
        }
        //模拟延时
        Thread.sleep(100);
        System.out.println(Thread.currentThread().getName()+"拿到了第"+ticketNums--+"张票");


    }
}
