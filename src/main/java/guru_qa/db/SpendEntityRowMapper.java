package guru_qa.db;

import guru_qa.data.Category;
import guru_qa.entity.SpendEntity;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SpendEntityRowMapper implements RowMapper<SpendEntity> {

    @Override
    public SpendEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        return SpendEntity.builder()
            .id(rs.getInt("id"))
            .account_id(rs.getInt("account_id"))
            .spendCategory(Category.valueOf(rs.getString("spend_category")))
            .spend(rs.getInt("spend"))
            .description(rs.getString("description"))
            .build();
    }
}
