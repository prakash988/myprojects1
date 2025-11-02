package com.bcpraha.prj.hdsm.dal.common.vbmonitor;

import com.bcpraha.prj.hdsm.bl.common.vbmonitor.BCnVbMonitorPeriodType;
import com.bcpraha.prj.hdsm.dal.common.BCcCommonEnumBenutzerType;

/**
 * <p>
 * Title: {@link BCcVbmonitorPeriodType}
 * </p>
 * <p>
 * Description: VB monitor period type for VB monitor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/15/2019 3:54 PM
 */
public class BCcVbmonitorPeriodType extends BCcCommonEnumBenutzerType<BCnVbMonitorPeriodType> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.vbmonitor.BCcVbmonitorPeriodType";

	/**
	 * Constructs {@link BCcVbmonitorPeriodType}
	 */
	public BCcVbmonitorPeriodType() {
		super(BCnVbMonitorPeriodType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
