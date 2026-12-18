package guru_qa.service;

import guru_qa.data.Category;
import guru_qa.db.AccountRepository;
import guru_qa.db.SpendRepository;
import guru_qa.db.impl.PostgresAccountRepository;
import guru_qa.db.impl.PostgresSpendRepository;
import guru_qa.entity.AccountEntity;
import guru_qa.entity.SpendEntity;

import javax.swing.*;
import java.util.Arrays;

public class SpendService {

    private final SpendRepository spendRepository = new PostgresSpendRepository();
    private final AccountRepository accountRepository = new PostgresAccountRepository();

    public void doSpend(AccountEntity account) {

        int index = JOptionPane.showOptionDialog(
            null,
            "Категория",
            "Выберите категорию траты",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.PLAIN_MESSAGE,
            null,
            Arrays.stream(Category.values()).map(Category::getDescription)
                .toArray(String[]::new),
            Category.BAR.getDescription()
        );
        Category selected = Category.values()[index];

        int spendValue = Integer.parseInt(
            JOptionPane.showInputDialog("Введите размер траты")
        );
        String desc = JOptionPane.showInputDialog("Введите описание траты");
        if (isSpendAcceptedForGivenUser(account, spendValue)) {
            SpendEntity spend = SpendEntity.builder()
                .spend(spendValue)
                .spendCategory(selected)
                .description(desc)
                .accountId(account.getId()).build();

            spendRepository.addSpend(spend);

            account.setValue(account.getValue() - spendValue);
            accountRepository.updateAccount(account);

        } else {
            JOptionPane.showMessageDialog(
                null,
                "Невозможно совершить списание",
                "Ошивка",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void showAllSpends(AccountEntity account) {

        Object[][] rows = spendRepository.getAllForAccount(account)
            .stream()
            .map(spend -> new Object[]{
                spend.getSpendCategory().getDescription(),
                spend.getSpend(),
                spend.getDescription()
            })
            .toArray(Object[][]::new);

        Object[] headers = {"Категория", "Размер траты", "Описание траты"};

        JTable table = new JTable(rows, headers);
        JOptionPane.showMessageDialog(null, new JScrollPane(table));

    }

    private boolean isSpendAcceptedForGivenUser(AccountEntity user, int spend) {
        if (spend <= 0) {
            return false;
        }
        return !(user.getValue() < spend);
    }
}
