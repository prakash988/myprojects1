package com.bcpraha.prj.sdbp.dal.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import com.bcpraha.common.hibernate.type.BCcAbstractEntityDependentDataIdUserType;

/**
 * <p>
 * Title: {@link BCcCommonDataIdUserType}
 * </p>
 * <p>
 * Description: Common DataId user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.8.2013 8:39:30
 */
public class BCcCommonDataIdUserType extends BCcAbstractEntityDependentDataIdUserType<Long> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType";

	public static final String ROOT_FIELD = "rootField";

	@Override
	protected String getParameterName() {
		return ROOT_FIELD;
	}

	@Override
	protected int getSqlType() {
		return Types.INTEGER;
	}

	@Override
	public Class<Long> getUnderlyingClass() {
		return Long.class;
	}

	@Override
	protected Long readDataIdValue(ResultSet aResultSet, String aFieldName) throws SQLException {
		Long dataIdValue = aResultSet.getLong(aFieldName);
		if (aResultSet.wasNull()) {
			dataIdValue = null;
		}
		return dataIdValue;
	}

	@Override
	protected void writeDataIdValue(PreparedStatement aPreparedStatement, int aIndex, Long aValue) throws SQLException {
		aPreparedStatement.setLong(aIndex, aValue);
	}

	@Override
	protected Long convertDataIdValue(Object aDataIdValue) {
		if (aDataIdValue instanceof Number) {
			return ((Number) aDataIdValue).longValue();
		}
		else if (aDataIdValue instanceof String) {
			return Long.valueOf((String) aDataIdValue);
		}
		else {
			throw new IllegalArgumentException("Invalid dataIdValue format [" + aDataIdValue + "]!");
		}
	}

}
