package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCorrectionPlanningParameterCarModelConditionOTO}
 * </p>
 * <p>
 * Description: The car model conditions for the correction planning parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 31.10.2023 10:37
 */
@PlTO
public interface BCiCorrectionPlanningParameterCarModelConditionOTO extends BCiOutputDataObject {

	/**
	 * @return the list of included car model patterns in the format XXXXXX/YYY
	 */
	List<String> getIncludedCarModelPatternList();

	/**
	 * @return the list of excluded car model patterns in the format XXXXXX/YYY
	 */
	List<String> getExcludedCarModelPatternList();

}
