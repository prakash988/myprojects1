package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiScoringGroupFacadeTestParameter}
 * </p>
 * <p>
 * Description: BCiScoringGroupFacadeTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 14:44
 */
public interface BCiScoringGroupFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return scoring group test parameter
	 */
	BCiScoringGroupTestParameter getScoringGroupTestParameter();

	/**
	 * @return scoring group car model test parameter
	 */
	BCiScoringGroupCarModelTestParameter getScoringGroupCarModelTestParameter();
}
