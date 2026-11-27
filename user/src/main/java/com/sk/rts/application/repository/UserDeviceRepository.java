package com.sk.rts.application.repository;

import com.sk.rts.application.entity.UserDevice;
import com.sk.rts.application.jooq.Tables;
import com.sk.rts.application.jooq.tables.TableUserDevice;
import com.sk.rts.application.repository.base.BaseJooqRepository;
import io.vertx.core.Future;
import io.vertx.sqlclient.SqlConnection;
import lombok.extern.slf4j.Slf4j;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
public class UserDeviceRepository extends BaseJooqRepository<UserDevice, TableUserDevice> {

    public UserDeviceRepository(DSLContext dslContext) {
        super(dslContext, Tables.USER_DEVICE);
    }

    public Future<Long> insert(SqlConnection connection, UserDevice device) {
        return insert(connection, this.valuesBuilder()
                .set(Tables.USER_DEVICE.USER_ID, device.getUserId())
                .set(Tables.USER_DEVICE.PLATFORM, device.getPlatform())
                .set(Tables.USER_DEVICE.DEVICE_ID, device.getDeviceId())
                .set(Tables.USER_DEVICE.CREATE_TIME, device.getCreateTime())
                .build()
        );
    }
}
