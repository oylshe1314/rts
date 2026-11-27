package com.sk.rts.application.repository;

import com.sk.rts.application.entity.UserAccount;
import com.sk.rts.application.jooq.Tables;
import com.sk.rts.application.jooq.tables.TableUserAccount;
import com.sk.rts.application.repository.base.BaseJooqRepository;
import io.vertx.core.Future;
import io.vertx.sqlclient.SqlConnection;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;


@Repository
public class UserAccountRepository extends BaseJooqRepository<UserAccount, TableUserAccount> {

    public UserAccountRepository(DSLContext dslContext) {
        super(dslContext, Tables.USER_ACCOUNT);
    }

    public Future<Long> insert(SqlConnection connection, UserAccount account) {
        return insert(connection, this.valuesBuilder()
                .set(Tables.USER_ACCOUNT.ID, account.getId())
                .set(Tables.USER_ACCOUNT.USERNAME, account.getUsername())
                .set(Tables.USER_ACCOUNT.EMAIL, account.getEmail())
                .set(Tables.USER_ACCOUNT.PHONE, account.getPhone())
                .set(Tables.USER_ACCOUNT.PASSWORD, account.getPassword())
                .build()
        );
    }
}
