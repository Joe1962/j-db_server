/*
 * Copyright Joe1962
 * https://github.com/Joe1962
 */
package cu.joe1962.j_db_server.interfaces;

import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author joe1962
 * @param <T>
 */
public interface i_ParamBinder<T> {
	void bind(PreparedStatement pstmt, int index, T row) throws SQLException;
}

