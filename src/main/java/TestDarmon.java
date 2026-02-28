/**
 * @author DDDJ
 **/
//测试守护线程
public class TestDarmon {
    public static void main(String[] args) {
        God god = new God();
        You1 you = new You1();

        Thread thread = new Thread(god);
        thread.setDaemon(true);//默认false表示用户线程，true表示守护线程
        thread.start();

        Thread thread1 = new Thread(you);
        thread1.start();

    }
}

class God implements Runnable{
    @Override
    public void run() {
        while(true){
            System.out.println("上帝在保佑你");
        }
    }
}

class You1 implements Runnable{
    @Override
    public void run() {
        System.out.println("你出生了");
        for (int i = 0; i < 30000; i++) {
            System.out.println("你还活着");
        }
        System.out.println("======Good Bye======");
    }
}