
class Account {

    int balance;
}

public class Q3 {

    public static void main(String[] args) {

        Account x = new Account();
        x.balance = 100;
        Account y = x;
        y.balance = 500;
        System.out.println(x.balance); // first print
        y = new Account();
        y.balance = 1;
        System.out.println(x.balance); // second print
    }
}
