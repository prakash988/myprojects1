package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPrizeRefusalDeadlineTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the prize refusal deadline type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1494 $
 * @date 13.5.2019 9:22:39
 */
public class BCcPrizeRefusalDeadlineTypeEnumUserType extends BCcCommonEnumUserType<BCnPrizeRefusalDeadlineType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcPrizeRefusalDeadlineTypeEnumUserType";

	/**
	 * Constructs {@link BCcPrizeRefusalDeadlineTypeEnumUserType}
	 */
	public BCcPrizeRefusalDeadlineTypeEnumUserType() {
		super(BCnPrizeRefusalDeadlineType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
