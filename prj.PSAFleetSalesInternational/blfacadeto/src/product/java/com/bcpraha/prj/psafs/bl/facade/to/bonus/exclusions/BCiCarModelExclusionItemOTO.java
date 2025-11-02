package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelExclusionItemOTO}
 * </p>
 * <p>
 * Description: Car model exclusion item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2021 15:02
 */
@PlTO(idProperty = "carModelId")
public interface BCiCarModelExclusionItemOTO extends BCiBonusExclusionConditionItemOTO {

	/**
	 * @return the carModelId
	 */
	BCcDataId getCarModelId();

	/**
	 * @return carModelCode
	 */
	String getCarModelCode();

	/**
	 * @return carModelSetName
	 */
	String getCarModelName();

}
