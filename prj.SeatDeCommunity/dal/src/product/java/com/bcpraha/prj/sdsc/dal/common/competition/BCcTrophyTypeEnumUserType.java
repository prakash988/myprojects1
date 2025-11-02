package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcTrophyTypeEnumUserType}</p>
 * <p>Description: User type for trophy type enum</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 16.12.2010 16:41:39
 * @version $Rev: 1494 $
 *
 */
public class BCcTrophyTypeEnumUserType extends BCcCommonEnumUserType<BCnTrophyType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophyTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcTrophyTypeEnumUserType}
	 */
	public BCcTrophyTypeEnumUserType() {
		super(BCnTrophyType.class);
	}

}
