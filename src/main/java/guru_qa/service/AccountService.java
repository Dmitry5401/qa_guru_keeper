package guru_qa.service;

import guru_qa.db.AccountRepository;
import guru_qa.db.impl.PostgresAccountRepository;
import guru_qa.entity.AccountEntity;

import javax.swing.*;

public class AccountService {

    private final AccountRepository accountRepository = new PostgresAccountRepository();

    public AccountEntity login() {
        String accountName = JOptionPane.showInputDialog("Представьтесь, пожалуйста");
        AccountEntity workAccount = accountRepository.getByName(accountName);
        if (workAccount == null) {
            int balance = Integer.parseInt(JOptionPane.showInputDialog("Введите баланс:"));

            AccountEntity account = AccountEntity.builder()
                .name(accountName)
                .value(balance)
                .build();

            accountRepository.addAccount(account);
            return accountRepository.getByName(accountName);
        } else return workAccount;
    }

    public void showCurrentBalance(AccountEntity entity) {
        JOptionPane.showMessageDialog(null,
            "Текущий баланс " + entity.getValue(),
            "Баланс",
            JOptionPane.INFORMATION_MESSAGE);
    }

}
