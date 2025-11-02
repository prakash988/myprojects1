package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcLotteryTypeEnumUserType}</p>
 * <p>Description: User type for lottery type enum</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 10.09.2012 12:42:39
 * @version $Rev: 2301 $
 *
 */
public class BCcLotteryTypeEnumUserType extends BCcCommonEnumUserType<BCnLotteryType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcLotteryTypeEnumUserType}
	 */
	public BCcLotteryTypeEnumUserType() {
		super(BCnLotteryType.class);
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.type.BCcAbstractEnumUserType#isNullSupported()
	 */
	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
