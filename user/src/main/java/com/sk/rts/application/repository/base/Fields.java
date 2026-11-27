package com.sk.rts.application.repository.base;

import org.jooq.Record;
import org.jooq.Table;
import org.jooq.TableField;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Fields {
    private final List<TableField<Record, ?>> list;

    private Fields(List<TableField<Record, ?>> list) {
        this.list = list;
    }

    protected Collection<TableField<Record, ?>> getList() {
        return this.list;
    }

    public static Fields.Builder builder(Table<?> table) {
        return new Fields.Builder(table);
    }

    public static class Builder {
        private final Table<?> table;
        private final List<TableField<Record, ?>> list;

        public Builder(Table<?> table) {
            this.table = table;
            this.list = new ArrayList<>();
        }

        private void checkField(TableField<Record, ?> field) {
            if (!this.table.equals(field.getTable())) {
                throw new IllegalArgumentException(String.format("The field '%s' does not belong to table '%s'", field.getName(), this.table.getName()));
            }
        }

        public Builder add(TableField<Record, ?> field) {
            this.checkField(field);
            this.list.add(field);
            return this;
        }

        public Fields build() {
            if (this.list.isEmpty()) {
                throw new IllegalArgumentException("The fields is empty");
            }
            return new Fields(Collections.unmodifiableList(this.list));
        }
    }
}
