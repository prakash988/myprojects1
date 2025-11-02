package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCompetitionTypeEnumUserType}</p>
 * <p>Description: User type for competition type enum</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 16.12.2010 16:41:39
 * @version $Rev: 1494 $
 *
 */
public class BCcCompetitionTypeEnumUserType extends BCcCommonEnumUserType<BCnCompetitionType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcCompetitionTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCompetitionTypeEnumUserType}
	 */
	public BCcCompetitionTypeEnumUserType() {
		super(BCnCompetitionType.class);
	}

}
