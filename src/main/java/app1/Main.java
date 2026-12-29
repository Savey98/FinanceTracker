package app1;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Optional;

public class Main {
    static void main() {
        Transaction apple = new Transaction(
                TransactionType.OUTGOING,
                "Apple from Walmart",
                "Food",
                "Healthy Food Regiment",
                LocalDate.of(2026, 5, 10),
                BigDecimal.valueOf(2.99)
                );

        Transaction paycheck = new Transaction(
                TransactionType.INCOMING,
                "Bi-Weekly Salary",
                "Paychecks/Salary",
                "Payment from APSU job",
                LocalDate.of(2026, 2, 10),
                BigDecimal.valueOf(100)
        );

        Transaction transport = new Transaction(
                TransactionType.OUTGOING,
                "Uber",
                "Transportation",
                "Uber ride to John Doe's house",
                LocalDate.of(2026, 5, 15),
                BigDecimal.valueOf(17.25)
        );

        Transaction whataburger = new Transaction(
                TransactionType.OUTGOING,
                "Whataburger cheese burger and fries",
                "Food",
                "Cheat meal",
                LocalDate.of(2026, 5, 17),
                BigDecimal.valueOf(18.95)
        );

        //TransactionManager Test
        TransactionManager mainManager = new TransactionManager();
        mainManager.addTransaction(apple);
        mainManager.addTransaction(paycheck);
        mainManager.addTransaction(transport);
        mainManager.addTransaction(whataburger);

        //Without toString
        System.out.printf("Transaction: %s\nItem Description: %s\nCategory: %s\nNote: %s\nTime: %s\nAmount: $%.2f\n\n",
                apple.getType(), apple.getDescription(), apple.getCategory(), apple.getNote(), apple.getDate(), apple.getAmount());

        //Total Balance and Delete Transaction Test
        System.out.printf("Your total balance: $%.2f\n\n", mainManager.getBalance());
        //mainManager.deleteTransaction(2);
        //System.out.printf("Balance after delete: $%.2f\n", mainManager.getBalance());
        System.out.println(mainManager.deleteTransaction(99));
        System.out.println();

        //Find Transaction Test
        Optional<Transaction> fake = mainManager.findById(55);
        fake.ifPresent(transaction -> System.out.println(transaction.getCategory()));
        Optional<Transaction> find = mainManager.findById(1);
        find.ifPresent(transaction -> System.out.println(transaction.toString()));

        //Edit Transaction Test
        //mainManager.editTransaction(2, apple);
        System.out.println();

        System.out.println(mainManager.getTotal(TransactionType.INCOMING));
        System.out.println(mainManager.getBalance());
        System.out.println();
        System.out.println(mainManager.getSpendingByCategory());
        System.out.println(mainManager.getTotal(TransactionType.OUTGOING, YearMonth.of(2026, 5)));
        System.out.println(mainManager.getTotal(TransactionType.OUTGOING, YearMonth.of(2026, 2)));
        System.out.println(mainManager.getTotal(TransactionType.INCOMING, YearMonth.of(2026, 2)));
        System.out.println(mainManager.getBalance(YearMonth.of(2026, 2)));
    }
}
