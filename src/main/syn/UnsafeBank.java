/**
 * @author DDDJ
 **/
//不安全取钱
public class UnsafeBank {
    public static void main(String[] args) {

        Account account = new Account(1000000,"彩礼");
        Drawing you = new Drawing(account,50000,"你");
        Drawing girlfriend = new Drawing(account,100000,"脑婆");
        you.start();
        girlfriend.start();

    }
}


//账户
class Account{
    int money;
    String name;

    public Account(int money, String name) {
        this.money = money;
        this.name = name;
    }
}

//银行：模拟取款
class Drawing extends Thread{
    Account account;//账户
    int drawingMoney;
    int nowMoney;

    public Drawing(Account account, int drawingMoney, String name) {
        super(name);
        this.account = account;
        this.drawingMoney = drawingMoney;


    }
//取钱
    @Override
    public void run() {
        synchronized( account) {
            //判断有没有钱
            if (account.money - drawingMoney < 0) {
                System.out.println(Thread.currentThread().getName() + "钱不够，取不了");
                return;
            }
            //模拟延时
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            //剩余余额=卡内余额-取出的钱
            account.money = account.money - drawingMoney;
            //手里的钱=原先手里的钱+取的钱
            nowMoney = nowMoney + drawingMoney;
            System.out.println(account.name + "余额为：" + account.money);
            //Thread.currentThread().getName()=this.getName()因为继承了
            System.out.println(this.getName() + "手里的钱：" + nowMoney);
        }

    }
}

