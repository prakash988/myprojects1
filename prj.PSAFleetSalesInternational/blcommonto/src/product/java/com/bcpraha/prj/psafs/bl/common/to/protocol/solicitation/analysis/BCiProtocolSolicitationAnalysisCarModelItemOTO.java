package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupCarModelState;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisCarModelItemOTO}
 * </p>
 * <p>
 * Description: the protocol solicitation analysis car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.11.2023 23:31:00
 */
@BlTO
@PlTO(idProperty = "carModelId")
public interface BCiProtocolSolicitationAnalysisCarModelItemOTO extends BCiProtocolSolicitationAnalysisCommonItemOTO {

	/**
	 * @return the identifier of the car model
	 */
	BCcDataId getCarModelId();

	/**
	 * @return the sortOrder
	 */
	Integer getSortOrder();

	/**
	 * @return the car model code
	 */
	String getCarModelCode();

	/**
	 * @return the car model name
	 */
	String getCarModelName();

	/**
	 * @return the car model state
	 */
	BCnScoringGroupCarModelState getCarModelState();

	/**
	 * @return the map with dynamic restriction values - new discount
	 */
	Map<String, BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO> getAnalysisNewDiscountValueMap();

}
