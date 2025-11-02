package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcLotteryPrizeParameterTypeEnumUserType}</p>
 * <p>Description: User type for lottery prize parameter type enum</p>
 * <p>Copyright: Copyright (c) 2017 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2301 $
 * @date 5.10.2017 20:09:39
 */
public class BCcLotteryPrizeParameterTypeEnumUserType extends BCcCommonEnumUserType<BCnLotteryPrizeParameterType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryPrizeParameterTypeEnumUserType";

	/**
	 * Constructs {@link BCcLotteryPrizeParameterTypeEnumUserType}
	 */
	public BCcLotteryPrizeParameterTypeEnumUserType() {
		super(BCnLotteryPrizeParameterType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
