package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcLotteryDrawStateEnumUserType}</p>
 * <p>Description: User type for lottery draw state enum</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 15.09.2012 21:30:39
 * @version $Rev: 2301 $
 *
 */
public class BCcLotteryDrawStateEnumUserType extends BCcCommonEnumUserType<BCnLotteryDrawState> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryDrawStateEnumUserType"; 
	
	/**
	 * Constructs {@link BCcLotteryDrawStateEnumUserType}
	 */
	public BCcLotteryDrawStateEnumUserType() {
		super(BCnLotteryDrawState.class);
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
