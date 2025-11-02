package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyComparisonType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcTrophyComparisonTypeEnumUserType}</p>
 * <p>Description: User type for trophy comparison type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 20.2.2013 17:36:39
 * @version $Rev: 2025 $
 *
 */
public class BCcTrophyComparisonTypeEnumUserType extends BCcCommonEnumUserType<BCnTrophyComparisonType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophyComparisonTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcTrophyComparisonTypeEnumUserType}
	 */
	public BCcTrophyComparisonTypeEnumUserType() {
		super(BCnTrophyComparisonType.class);
	}

}
