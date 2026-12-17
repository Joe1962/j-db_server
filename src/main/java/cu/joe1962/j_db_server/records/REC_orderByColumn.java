/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_db_server.records;

import cu.joe1962.j_db_server.enums.OrderByOperators;

/**
 *
 * @author joe1962
 */
public record REC_orderByColumn(
	String columnName,
	OrderByOperators obOp
) {}
