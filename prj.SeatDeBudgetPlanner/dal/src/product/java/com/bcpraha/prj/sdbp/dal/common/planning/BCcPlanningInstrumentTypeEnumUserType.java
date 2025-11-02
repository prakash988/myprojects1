package com.bcpraha.prj.sdbp.dal.common.planning;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPlanningInstrumentTypeEnumUserType}
 * </p>
 * <p>
 * Description: Data source type user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2019 9:04
 */
public class BCcPlanningInstrumentTypeEnumUserType extends BCcCommonEnumUserType<BCnPlanningInstrumentType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningInstrumentTypeEnumUserType";

	/**
	 * Constructs {@link BCcPlanningInstrumentTypeEnumUserType}
	 */
	public BCcPlanningInstrumentTypeEnumUserType() {
		super(BCnPlanningInstrumentType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
