package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnExtraLotteryTicketType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcExtraLotteryTicketTypeEnumUserType}</p>
 * <p>Description: User type for extra lottery ticket type enum</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 10.09.2012 12:42:39
 * @version $Rev: 2301 $
 *
 */
public class BCcExtraLotteryTicketTypeEnumUserType extends BCcCommonEnumUserType<BCnExtraLotteryTicketType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcExtraLotteryTicketTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcExtraLotteryTicketTypeEnumUserType}
	 */
	public BCcExtraLotteryTicketTypeEnumUserType() {
		super(BCnExtraLotteryTicketType.class);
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
