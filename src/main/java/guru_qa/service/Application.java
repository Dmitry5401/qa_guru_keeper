package guru_qa.service;

import guru_qa.entity.AccountEntity;

public class Application {

    private final AccountService accountService = new AccountService();
    private final SpendService spendService = new SpendService();

    public void run() {
        AccountEntity accountEntity = accountService.login();
        accountService.showCurrentBalance(accountEntity);
        spendService.doSpend(accountEntity);
        accountService.showCurrentBalance(accountEntity);
        spendService.showAllSpends(accountEntity);

    }
}
