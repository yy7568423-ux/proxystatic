/**
 * @author DDDJ
 **/
//生产者消费者问题，信号灯法，标志位解决
public class TestPC2 {
    public static void main(String[] args) {
        TV tv = new TV();
        new player(tv).start();
        new Watcher(tv).start();
    }
}

//生产者-->演员
class player extends Thread{
    TV tv;
    public player(TV tv){
        this.tv = tv;
    }

    @Override
    public void run() {
        super.run();
        for (int i = 0; i < 20; i++) {
            if(i/2==0){this.tv.play("中国新说唱");
        }else{
            this.tv.play("抖音：记录美好生活");
        }
        }
    }
}

//消费者-->观众
class Watcher extends Thread{
    TV tv;
    public Watcher(TV tv){
        this.tv = tv;
    }

    @Override
    public void run() {
        super.run();
        for (int i = 0; i < 20; i++) {
            this.tv.watch();
        }
    }
}

//产品-->节目
class TV{
    //演员表演，观众等待
    //观众观看，演员等待
    String voice;
    Boolean flag = true;

    //表演
    public synchronized void play(String voice){
        if (!this.flag){
            try {
                this.wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("演员表演了:"+voice);
        //通知观众观看
        this.voice = voice;
        this.flag = !this.flag;
        this.notifyAll();
    }

    //观看
    public synchronized void watch(){
        if (this.flag){
            try {
                this.wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("观众观看了:"+this.voice);
        //通知演员表演
        this.flag = !this.flag;
        this.notifyAll();
    }
}