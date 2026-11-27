package com.sk.rts.application.entity;

import com.sk.rts.application.entity.base.BaseEntity;
import com.sk.rts.application.jooq.Tables;
import com.sk.rts.application.repository.base.Fields;
import io.vertx.sqlclient.Row;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class UserDevice extends BaseEntity {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 平台
     */
    private String platform;

    /**
     * 序列号
     */
    private String deviceId;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;

    public static Fields fields() {
        return Fields.builder(Tables.USER_DEVICE)
                .add(Tables.USER_DEVICE.ID)
                .add(Tables.USER_DEVICE.USER_ID)
                .add(Tables.USER_DEVICE.PLATFORM)
                .add(Tables.USER_DEVICE.DEVICE_ID)
                .add(Tables.USER_DEVICE.CREATE_TIME)
                .build();
    }

    public static UserDevice fromRow(Row row) {
        return fromRow(row, 0);
    }

    public static UserDevice fromRow(Row row, int indexOffset) {
        UserDevice device = new UserDevice();
        device.setId(row.getLong(indexOffset + 0));
        device.setUserId(row.getLong(indexOffset + 1));
        device.setPlatform(row.getString(indexOffset + 2));
        device.setDeviceId(row.getString(indexOffset + 3));
        device.setCreateTime(row.getOffsetDateTime(indexOffset + 4));
        return device;
    }
}
