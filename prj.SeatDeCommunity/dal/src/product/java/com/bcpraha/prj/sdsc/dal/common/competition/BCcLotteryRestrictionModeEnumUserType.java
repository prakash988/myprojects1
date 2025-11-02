package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcLotteryRestrictionModeEnumUserType}</p>
 * <p>Description: User type for lottery restriction mode enum</p>
 * <p>Copyright: Copyright (c) 2017 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2301 $
 * @date 20.12.2017 14:38:39
 */
public class BCcLotteryRestrictionModeEnumUserType extends BCcCommonEnumUserType<BCnLotteryRestrictionMode> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryRestrictionModeEnumUserType";

	/**
	 * Constructs {@link BCcLotteryRestrictionModeEnumUserType}
	 */
	public BCcLotteryRestrictionModeEnumUserType() {
		super(BCnLotteryRestrictionMode.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
