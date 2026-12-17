/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_db_server.records;

import cu.joe1962.j_db_server.enums.ComparisonOperators;

/**
 *
 * @author joe1962
 */

public record REC_FieldValueComparison (
	String fieldName,
	Object fieldValue,
	ComparisonOperators comparison
){}
