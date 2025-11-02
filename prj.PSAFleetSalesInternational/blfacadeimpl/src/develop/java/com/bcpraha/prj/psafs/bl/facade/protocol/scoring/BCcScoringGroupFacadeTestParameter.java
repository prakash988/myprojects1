package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcScoringGroupFacadeTestParameter}
 * </p>
 * <p>
 * Description: Scoring group facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 26.07.2023 9:07
 */
public class BCcScoringGroupFacadeTestParameter extends BCcCommonTestParameter
		implements BCiScoringGroupFacadeTestParameter {

	private final BCiScoringGroupTestParameter scoringGroupTestParameter;
	private final BCiScoringGroupCarModelTestParameter scoringGroupCarModelTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aScoringGroupTestParameter scoring group test parameter
	 * @param aScoringGroupCarModelTestParameter scoring group car model test parameter
	 */
	public BCcScoringGroupFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiScoringGroupTestParameter aScoringGroupTestParameter,
			BCiScoringGroupCarModelTestParameter aScoringGroupCarModelTestParameter) {
		super(aUserTestParameter);
		scoringGroupTestParameter = aScoringGroupTestParameter;
		scoringGroupCarModelTestParameter = aScoringGroupCarModelTestParameter;
	}

	/**
	 * @return the scoringGroupTestParameter
	 */
	@Override
	public BCiScoringGroupTestParameter getScoringGroupTestParameter() {
		return scoringGroupTestParameter;
	}

	/**
	 * @return the scoringGroupCarModelTestParameter
	 */
	@Override
	public BCiScoringGroupCarModelTestParameter getScoringGroupCarModelTestParameter() {
		return scoringGroupCarModelTestParameter;
	}
}
