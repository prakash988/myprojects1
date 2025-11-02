package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionOverviewType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCompetitionOverviewTypeEnumUserType}</p>
 * <p>Description: User type for competition view type enum</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 4.10.2012 22:30:39
 * @version $Rev: 1840 $
 *
 */
public class BCcCompetitionOverviewTypeEnumUserType extends BCcCommonEnumUserType<BCnCompetitionOverviewType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcCompetitionOverviewTypeEnumUserType";
	
	/**
	 * Constructs {@link BCcCompetitionOverviewTypeEnumUserType}
	 */
	public BCcCompetitionOverviewTypeEnumUserType() {
		super(BCnCompetitionOverviewType.class);
	}

}
