package com.bcpraha.prj.hdsm.dal.common.system.reportschablone;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;

/**
 * <p>
 * Title: {@link BCcReportSchabloneProgramCodeEnumUserType}
 * </p>
 * <p>
 * Description: BCcReportSchabloneProgramCodeEnumUserType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 12:03 PM
 */
public class BCcReportSchabloneProgramCodeEnumUserType extends BCcAbstractEnumStringUserType<BCnReportSchabloneProgramCode> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.system.reportschablone.BCcReportSchabloneProgramCodeEnumUserType";

	/**
	 * Constructor
	 */
	public BCcReportSchabloneProgramCodeEnumUserType() {
		super(BCnReportSchabloneProgramCode.class);
	}
}

