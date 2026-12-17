/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_db_server.interfaces;

/**
 *
 * @author joe1962
 * @param <T>
 */
@FunctionalInterface
public interface i_ColumnSetter<T> {
	void set(T tuple, Object value);
}

