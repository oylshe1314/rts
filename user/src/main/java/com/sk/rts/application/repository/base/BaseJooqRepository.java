package com.sk.rts.application.repository.base;

import io.vertx.core.Future;
import io.vertx.sqlclient.Row;
import io.vertx.sqlclient.SqlConnection;
import io.vertx.sqlclient.Tuple;
import lombok.extern.slf4j.Slf4j;
import org.jooq.*;
import org.jooq.Record;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;

@Slf4j
public abstract class BaseJooqRepository<E, T extends Table<Record>> {

    protected final DSLContext dslContext;
    protected final T table;

    protected BaseJooqRepository(DSLContext dslContext, T table) {
        this.dslContext = dslContext;
        this.table = table;
    }

    public Future<E> queryOne(SqlConnection connection, Fields fields, Function<Row, E> reader, Condition... conditions) {
        Select<?> query = dslContext.select(fields.getList()).from(table).where(conditions);
        if (conditions.length == 0) {
            String sql = query.getSQL();
            log.debug("SQL: {}", sql);
            return connection.query(sql).execute().map(rows -> {
                if (rows.size() == 0) {
                    return null;
                }

                return reader.apply(rows.iterator().next());
            });
        } else {
            query = ((SelectWhereStep<?>) query).where(conditions);

            String sql = query.getSQL();
            List<Object> arg = query.getBindValues();
            log.debug("SQL: {}", sql);
            log.debug("ARG: {}", arg);
            return connection.preparedQuery(sql).execute(Tuple.tuple(arg)).map(rows -> {
                if (rows.size() == 0) {
                    return null;
                }

                return reader.apply(rows.iterator().next());
            });
        }
    }

    public Future<List<E>> queryAll(SqlConnection connection, Fields fields, Function<Row, E> reader, Condition... conditions) {
        Select<?> query = dslContext.select(fields.getList()).from(table).where(conditions);
        if (conditions.length == 0) {
            String sql = query.getSQL();
            log.debug("SQL: {}", sql);
            return connection.query(sql).execute().map(rows -> rows.stream().map(reader).toList());
        } else {
            query = ((SelectWhereStep<?>) query).where(conditions);

            String sql = query.getSQL();
            List<Object> arg = query.getBindValues();
            log.debug("SQL: {}", sql);
            log.debug("ARG: {}", arg);
            return connection.preparedQuery(sql).execute(Tuple.tuple(arg)).map(rows -> rows.stream().map(reader).toList());
        }
    }

    public Future<Long> insert(SqlConnection connection, Values values) {
        Insert<?> query = dslContext.insertInto(table).set(values.getMap());

        String sql = query.getSQL();
        List<Object> arg = query.getBindValues();
        log.debug("SQL: {}", sql);
        log.debug("ARG: {}", arg);
        return connection.preparedQuery(sql).execute(Tuple.tuple(arg)).map(rows -> (long) rows.rowCount());
    }

    public Future<Long> insert(SqlConnection connection, Collection<Values> valuesCollection) {
        if (valuesCollection.size() == 0) {
            throw new IllegalArgumentException("The values can not be empty");
        }

        Insert<?> query = dslContext.insertInto(table, valuesCollection.iterator().next().getFields());
        for (Values values : valuesCollection) {
            query = ((InsertSetStep) query).values(values.getValues());
        }

        String sql = query.getSQL();
        List<Object> arg = query.getBindValues();
        log.debug("SQL: {}", sql);
        log.debug("ARG: {}", arg);
        return connection.preparedQuery(sql).execute(Tuple.tuple(arg)).map(rows -> (long) rows.rowCount());
    }

    public Future<Long> update(SqlConnection connection, Values values, Condition... conditions) {
        if (conditions.length == 0) {
            throw new IllegalArgumentException("The conditions can not be empty");
        }

        Update<?> query = dslContext.update(table).set(values.getMap()).where(conditions);

        String sql = query.getSQL();
        List<Object> arg = query.getBindValues();
        log.debug("SQL: {}", sql);
        log.debug("ARG: {}", arg);
        return connection.preparedQuery(sql).execute(Tuple.tuple(arg)).map(rows -> (long) rows.rowCount());
    }

    public Future<Long> delete(SqlConnection connection, Condition... conditions) {
        if (conditions.length == 0) {
            throw new IllegalArgumentException("The conditions can not be empty");
        }

        Delete<?> query = dslContext.deleteFrom(table).where(conditions);

        String sql = query.getSQL();
        List<Object> arg = query.getBindValues();
        log.debug("SQL: {}", sql);
        log.debug("ARG: {}", arg);
        return connection.preparedQuery(sql).execute(Tuple.tuple(arg)).map(rows -> (long) rows.rowCount());
    }

    public Fields.Builder fieldsBuilder() {
        return Fields.builder(this.table);
    }

    public Values.Builder valuesBuilder() {
        return Values.builder(this.table);
    }
}
