package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCompetitionGroupTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for competition group type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 16.12.2010 16:41:39
 * @version $Rev: 1494 $
 */
public class BCcCompetitionGroupTypeEnumUserType extends BCcCommonEnumUserType<BCnCompetitionGroupType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcCompetitionGroupTypeEnumUserType";

	/**
	 * Constructs {@link BCcCompetitionGroupTypeEnumUserType}
	 */
	public BCcCompetitionGroupTypeEnumUserType() {
		super(BCnCompetitionGroupType.class);
	}

}
