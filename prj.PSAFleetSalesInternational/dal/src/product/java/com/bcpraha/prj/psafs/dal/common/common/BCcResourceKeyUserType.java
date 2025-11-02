package com.bcpraha.prj.psafs.dal.common.common;

import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Objects;

import org.hibernate.HibernateException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.usertype.UserType;

import com.bcpraha.common.common.resmng.BCcResourceKey;
import com.bcpraha.common.common.resmng.BCiResourceKey;

/**
 * <p>
 * Title: {@link BCcResourceKeyUserType}
 * </p>
 * <p>
 * Description: The resource key user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.09.2021 21:10
 */
public class BCcResourceKeyUserType implements UserType {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.common.BCcResourceKeyUserType";

	@Override
	public int[] sqlTypes() {
		return new int[] { Types.VARCHAR };
	}

	@Override
	public Class<BCiResourceKey> returnedClass() {
		return BCiResourceKey.class;
	}

	@Override
	public boolean equals(Object aX, Object aY) throws HibernateException {
		return Objects.equals(aX, aY);
	}

	@Override
	public int hashCode(Object aX) throws HibernateException {
		return aX == null ? 0 : aX.hashCode();
	}

	@Override
	public Object nullSafeGet(
			ResultSet aResultSet,
			String[] aNames,
			SharedSessionContractImplementor aSharedSessionContractImplementor,
			Object aOwner)
			throws HibernateException, SQLException {

		String resourceKeyValue = aResultSet.getString(aNames[0]);
		if (aResultSet.wasNull() || resourceKeyValue == null) {
			return null;
		}
		return new BCcResourceKey(resourceKeyValue);
	}

	@Override
	public void nullSafeSet(
			PreparedStatement aPreparedStatement,
			Object aValue,
			int aIndex,
			SharedSessionContractImplementor aSharedSessionContractImplementor)
			throws HibernateException, SQLException {
		if (aValue == null) {
			aPreparedStatement.setNull(aIndex, sqlTypes()[0]);
		}
		else {
			BCiResourceKey resourceKey = (BCiResourceKey) aValue;
			aPreparedStatement.setString(aIndex, resourceKey.getResourceKeyString());
		}
	}

	@Override
	public Object deepCopy(Object aValue) throws HibernateException {
		return aValue;
	}

	@Override
	public boolean isMutable() {
		return false;
	}

	@Override
	public Serializable disassemble(Object aValue) throws HibernateException {
		return (Serializable) aValue;
	}

	@Override
	public Object assemble(Serializable aCached, Object aOwner) throws HibernateException {
		return aCached;
	}

	@Override
	public Object replace(Object aOriginal, Object aTarget, Object aOwner) throws HibernateException {
		return aOriginal;
	}
}
