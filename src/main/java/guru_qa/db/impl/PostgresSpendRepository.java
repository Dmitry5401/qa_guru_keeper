package guru_qa.db.impl;

import guru_qa.db.DataSourceProvider;
import guru_qa.db.SpendEntityRowMapper;
import guru_qa.db.SpendRepository;
import guru_qa.entity.AccountEntity;
import guru_qa.entity.SpendEntity;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class PostgresSpendRepository implements SpendRepository {

    private static final JdbcTemplate template = new JdbcTemplate(
        DataSourceProvider.INSTANCE.getDataSource()
    );


    @Override
    public List<SpendEntity> getAllForAccount(AccountEntity account) {
        return template
            .query("SELECT * FROM public.spend WHERE account_id = ?"
                , new SpendEntityRowMapper()
                , account.getId());
    }

    @Override
    public void addSpend(SpendEntity spend) {
        template.update("INSERT INTO spend " +
                "(account_id, spend_category, spend, description) VALUES (?, ?, ?, ?)",
            spend.getAccount_id(),
            spend.getSpendCategory().toString(),
            spend.getSpend(),
            spend.getDescription()
        );
    }
}
