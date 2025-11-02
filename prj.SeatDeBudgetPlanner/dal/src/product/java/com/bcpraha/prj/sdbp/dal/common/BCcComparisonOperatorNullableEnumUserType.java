package com.bcpraha.prj.sdbp.dal.common;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.common.util.filter.BCnComparisonOperator;

/**
 * <p>
 * Title: {@link BCcComparisonOperatorNullableEnumUserType}
 * </p>
 * <p>
 * Description: Own defined {@link BCnComparisonOperator} user type for Hibernate internal use.
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev$
 * @date 6.9.2011 13:49:38
 */
public class BCcComparisonOperatorNullableEnumUserType extends BCcAbstractEnumStringUserType<BCnComparisonOperator> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.BCcComparisonOperatorNullableEnumUserType";

	/**
	 * Constructor
	 */
	public BCcComparisonOperatorNullableEnumUserType() {
		super(BCnComparisonOperator.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
