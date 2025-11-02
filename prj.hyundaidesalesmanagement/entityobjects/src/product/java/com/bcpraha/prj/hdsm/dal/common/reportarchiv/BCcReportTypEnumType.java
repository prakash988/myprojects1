package com.bcpraha.prj.hdsm.dal.common.reportarchiv;

import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.dal.common.BCcCommonEnumBenutzerType;

/**
 * <p>
 * Title: {@link BCcReportTypEnumType}
 * </p>
 * <p>
 * Description: Report typ for report archiv
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/24/2019 6:52 AM
 */
public class BCcReportTypEnumType extends BCcCommonEnumBenutzerType<BCnReportTyp> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.reportarchiv.BCcReportTypEnumType";

	/**
	 * Constructs {@link BCcReportTypEnumType}
	 */
	public BCcReportTypEnumType() {
		super(BCnReportTyp.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
