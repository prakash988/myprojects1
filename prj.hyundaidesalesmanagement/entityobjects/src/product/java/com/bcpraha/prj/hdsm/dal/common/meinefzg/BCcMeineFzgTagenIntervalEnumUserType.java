package com.bcpraha.prj.hdsm.dal.common.meinefzg;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgTagenInterval;

/**
 * <p>
 * Title: {@link BCcMeineFzgTagenIntervalEnumUserType}
 * </p>
 * <p>
 * Description: Enum user type for Tagen Interval from Meine Fahrzeuge module
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 20.12.2019 11:27:59
 */
public class BCcMeineFzgTagenIntervalEnumUserType  extends BCcAbstractEnumStringUserType<BCnMeineFzgTagenInterval>  {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.meinefzg.BCcMeineFzgTagenIntervalEnumUserType";

	/**
	 * Constructs {@link BCcMeineFzgTagenIntervalEnumUserType}
	 */
	public BCcMeineFzgTagenIntervalEnumUserType() {
		super(BCnMeineFzgTagenInterval.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
