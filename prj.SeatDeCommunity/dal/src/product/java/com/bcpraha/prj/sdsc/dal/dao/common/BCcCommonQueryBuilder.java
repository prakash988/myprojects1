package com.bcpraha.prj.sdsc.dal.dao.common;

import java.util.Date;

import org.hibernate.type.DateType;
import org.hibernate.type.IntegerType;
import org.hibernate.type.Type;

import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.querydsl.core.types.Expression;

/**
 * <p>
 * Title: {@link BCcCommonQueryBuilder}
 * </p>
 * <p>
 * Description: Common Query Dsl Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.11.2020 10:55
 */
public abstract class BCcCommonQueryBuilder<T> extends BCcQueryBuilder<T> {

	protected Expression<Integer> createIntegerProperty(Expression<Integer> aPropertyName, boolean aUseDefaultValue) {
		return createProperty(aPropertyName, 0, new IntegerType(), aUseDefaultValue);
	}

	protected Expression<Integer> createIdProperty(Expression<Integer> aPropertyName, boolean aUseDefaultValue) {
		return createProperty(aPropertyName, null, new IntegerType(), aUseDefaultValue);
	}

	protected Expression<Date> createDateProperty(Expression<Date> aPropertyName, boolean aUseDefaultValue) {
		return createProperty(aPropertyName, null, new DateType(), aUseDefaultValue);
	}

	private <S> Expression<S> createProperty(
			Expression<S> aProperty,
			Object aValue,
			Type aType,
			boolean aUseDefaultValue) {

		if (aUseDefaultValue) {
			return createSqlProjection(aValue, aType);
		}
		else {
			return aProperty;
		}
	}
}
