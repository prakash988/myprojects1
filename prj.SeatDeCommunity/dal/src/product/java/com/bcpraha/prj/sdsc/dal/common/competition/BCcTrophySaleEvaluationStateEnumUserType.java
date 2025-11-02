package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophySaleEvaluationState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcTrophySaleEvaluationStateEnumUserType}</p>
 * <p>Description: User type for the trophy sale evaluation state enum</p>
 * <p>Copyright: Copyright (c) 2019 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2025 $
 * @date 18.11.2019 18:58:39
 */
public class BCcTrophySaleEvaluationStateEnumUserType extends BCcCommonEnumUserType<BCnTrophySaleEvaluationState> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophySaleEvaluationStateEnumUserType";

	/**
	 * Constructs {@link BCcTrophySaleEvaluationStateEnumUserType}
	 */
	public BCcTrophySaleEvaluationStateEnumUserType() {
		super(BCnTrophySaleEvaluationState.class);
	}

}
