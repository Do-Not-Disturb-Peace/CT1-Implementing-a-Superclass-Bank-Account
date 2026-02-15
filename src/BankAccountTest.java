// BankAccountTest.java
public class BankAccountTest {

    public static void main(String[] args) {

        BankAccount basic = new BankAccount("LaToya", "Ellis", 1001);
        System.out.println(basic.deposit(808));
        System.out.println(basic.withdrawal(100));
        System.out.println(basic.accountSummary());
        System.out.println();

        CheckingAccount checking = new CheckingAccount("LaToya", "Ellis", 2001, 1.5);

        System.out.println(checking.deposit(733));
        System.out.println(checking.displayAccount());
        System.out.println();

        // Overdraft test
        System.out.println(checking.processWithdrawal(175)); // should trigger overdraft
        System.out.println(checking.displayAccount());
        System.out.println();

        // Normal withdrawal test
        System.out.println(checking.deposit(191));
        System.out.println(checking.processWithdrawal(60));
        System.out.println(checking.displayAccount());
    }
}

