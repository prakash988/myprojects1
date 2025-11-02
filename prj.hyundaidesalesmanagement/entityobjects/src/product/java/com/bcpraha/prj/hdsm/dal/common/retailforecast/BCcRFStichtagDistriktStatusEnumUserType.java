package com.bcpraha.prj.hdsm.dal.common.retailforecast;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFStichtagDistriktStatus;

/**
 * <p>
 * Title: {@link BCcRFStichtagDistriktStatusEnumUserType}
 * </p>
 * <p>
 * Description: BCcRFStichtagDistriktStatusEnumUserType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 06.10.2020 8:29
 */
public class BCcRFStichtagDistriktStatusEnumUserType extends BCcAbstractEnumStringUserType<BCnRFStichtagDistriktStatus> {
	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.retailforecast.BCcRFStichtagDistriktStatusEnumUserType";

	/**
	 * Constructor
	 */
	public BCcRFStichtagDistriktStatusEnumUserType() {
		super(BCnRFStichtagDistriktStatus.class);
	}
}