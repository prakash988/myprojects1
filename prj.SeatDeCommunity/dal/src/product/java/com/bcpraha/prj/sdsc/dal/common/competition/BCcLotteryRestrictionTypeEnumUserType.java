package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcLotteryRestrictionTypeEnumUserType}</p>
 * <p>Description: User type for lottery restriction type enum</p>
 * <p>Copyright: Copyright (c) 2017 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2301 $
 * @date 31.10.2017 15:41:39
 */
public class BCcLotteryRestrictionTypeEnumUserType extends BCcCommonEnumUserType<BCnLotteryRestrictionType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryRestrictionTypeEnumUserType";

	/**
	 * Constructs {@link BCcLotteryRestrictionTypeEnumUserType}
	 */
	public BCcLotteryRestrictionTypeEnumUserType() {
		super(BCnLotteryRestrictionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
