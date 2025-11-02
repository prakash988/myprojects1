package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyBonusType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcTrophyBonusTypeEnumUserType}</p>
 * <p>Description: User type for trophy bonus type enum</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 16.12.2010 16:41:39
 * @version $Rev: 2301 $
 *
 */
public class BCcTrophyBonusTypeEnumUserType extends BCcCommonEnumUserType<BCnTrophyBonusType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophyBonusTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcTrophyBonusTypeEnumUserType}
	 */
	public BCcTrophyBonusTypeEnumUserType() {
		super(BCnTrophyBonusType.class);
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.type.BCcAbstractEnumUserType#isNullSupported()
	 */
	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
