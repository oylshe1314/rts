package com.sk.rts.application.repository;

import com.sk.rts.application.entity.UserDetails;
import com.sk.rts.application.jooq.Tables;
import com.sk.rts.application.jooq.tables.TableUserDetails;
import com.sk.rts.application.repository.base.BaseJooqRepository;
import io.vertx.core.Future;
import io.vertx.sqlclient.SqlConnection;
import lombok.Getter;
import org.jooq.DSLContext;


@Getter
public class UserDetailsRepository extends BaseJooqRepository<UserDetails, TableUserDetails> {

    public UserDetailsRepository(DSLContext dslContext) {
        super(dslContext, Tables.USER_DETAILS);
    }

    public Future<Long> insert(SqlConnection connection, UserDetails details) {
        return insert(connection, valuesBuilder()
                .set(Tables.USER_DETAILS.ID, details.getId())
                .set(Tables.USER_DETAILS.NICKNAME, details.getNickname())
                .set(Tables.USER_DETAILS.AVATAR, details.getAvatar())
                .set(Tables.USER_DETAILS.GENDER, details.getGender())
                .set(Tables.USER_DETAILS.BIRTHDAY, details.getBirthday())
                .set(Tables.USER_DETAILS.CREATE_TIME, details.getCreateTime())
                .build()
        );
    }
}
