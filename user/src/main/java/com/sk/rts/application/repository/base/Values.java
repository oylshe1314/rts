package com.sk.rts.application.repository.base;

import org.jooq.Field;
import org.jooq.Record;
import org.jooq.Table;
import org.jooq.TableField;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Values {
    private final Map<TableField<Record, ?>, Object> map;

    private Values(Map<TableField<Record, ?>, Object> map) {
        this.map = map;
    }

    protected Map<TableField<Record, ?>, Object> getMap() {
        return map;
    }

    protected Collection<TableField<Record, ?>> getFields() {
        return this.map.keySet();
    }

    protected Collection<Object> getValues() {
        return this.map.values();
    }

    public static Builder builder(Table<?> table) {
        return new Builder(table);
    }

    public static class Builder {
        private final Table<?> table;
        private final Map<TableField<Record, ?>, Object> map;

        private Builder(Table<?> table) {
            this.table = table;
            this.map = new LinkedHashMap<>();
        }

        private void checkField(TableField<Record, ?> field) {
            if (!this.table.equals(field.getTable())) {
                throw new IllegalArgumentException(String.format("The field '%s' does not belong to table '%s'", field.getName(), this.table.getName()));
            }
        }

        public <T> Builder set(TableField<Record, T> field, T value) {
            this.checkField(field);
            this.map.put(field, value);
            return this;
        }

        public <T> Builder set(TableField<Record, T> field, Field<T> value) {
            this.checkField(field);
            this.map.put(field, value);
            return this;
        }

        public Values build() {
            if (this.map.isEmpty()) {
                throw new IllegalArgumentException("The fields is empty");
            }
            return new Values(Collections.unmodifiableMap(this.map));
        }
    }
}
