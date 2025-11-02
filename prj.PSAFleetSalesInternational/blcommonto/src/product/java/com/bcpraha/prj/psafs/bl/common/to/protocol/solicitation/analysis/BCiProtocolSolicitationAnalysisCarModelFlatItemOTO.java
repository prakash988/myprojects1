package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupCarModelState;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisCarModelFlatItemOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis car model flat item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 10:54
 */
@BlTO
public interface BCiProtocolSolicitationAnalysisCarModelFlatItemOTO extends BCiOutputDataObject {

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
	 * @return the map with protocol solicitation analysis current discount flat cell value
	 */
	Map<BCcDataId, BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> getProtocolSolicitationAnalysisCurrentDiscountFlatCellValueMap();

	/**
	 * @return the map with protocol solicitation analysis new discount flat cell value
	 */
	Map<BCcDataId, BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> getProtocolSolicitationAnalysisNewDiscountFlatCellValueMap();

	/**
	 * @return the map with protocol solicitation analysis data flat cell value
	 */
	Map<BCcDataId, Map<BCcDataId, BCiProtocolSolicitationAnalysisDataFlatCellValueOTO>> getProtocolSolicitationAnalysisDataFlatCellValueOTO();
}
