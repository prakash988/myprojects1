package com.bcpraha.prj.hdsm.dal.common.retailforecast;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFLimitZielTyp;

/**
 * <p>
 * Title: {@link BCcRFLimitZielTypEnumUserType}
 * </p>
 * <p>
 * Description: BCcRFLimitZielTypEnumUserType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 15.10.2020 13:05
 */
public class BCcRFLimitZielTypEnumUserType  extends BCcAbstractEnumStringUserType<BCnRFLimitZielTyp> {
	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.retailforecast.BCcRFLimitZielTypEnumUserType";

	/**
	 * Constructor
	 */
	public BCcRFLimitZielTypEnumUserType() {
		super(BCnRFLimitZielTyp.class);
	}
}