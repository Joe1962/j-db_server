/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_db_server.records;

import cu.joe1962.j_db_server.interfaces.i_ParamBinder;

/**
 *
 * @author joe1962
 */
public record REC_insertColumn<T>(
	String columnName,
	i_ParamBinder<T> binder
) {}

