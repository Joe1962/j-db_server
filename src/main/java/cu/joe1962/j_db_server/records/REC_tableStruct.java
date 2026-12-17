/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_db_server.records;

import cu.joe1962.j_db_server.interfaces.i_ColumnReader;
import cu.joe1962.j_db_server.interfaces.i_ColumnSetter;

/**
 *
 * @author joe1962
 */
public record REC_tableStruct<T>(
	String fieldName,
	i_ColumnReader reader,
	i_ColumnSetter<T> setter
) {}

