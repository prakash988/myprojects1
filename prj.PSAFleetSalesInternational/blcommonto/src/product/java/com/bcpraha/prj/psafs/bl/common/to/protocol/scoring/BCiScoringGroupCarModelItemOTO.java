package com.bcpraha.prj.psafs.bl.common.to.protocol.scoring;

import java.math.BigDecimal;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupCarModelItemOTO}
 * </p>
 * <p>
 * Description: Scoring group car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2023 10:42
 */
@BlTO
@PlTO(idProperty = "carModelId")
public interface BCiScoringGroupCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model ID
	 */
	BCcDataId getCarModelId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return discount map
	 */
	Map<String, BigDecimal> getDefaultDiscountValueMap();

}
