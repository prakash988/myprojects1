package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisDataFlatCellValueOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis data flat cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 13:17
 */
@BlTO
public interface BCiProtocolSolicitationAnalysisDataFlatCellValueOTO extends BCiOutputDataObject {

	/**
	 * @return protocol solicitation analysis data id
	 */
	BCcDataId getProtocolSolicitationAnalysisDataId();

	/**
	 * @return scoring group protocol base condition id
	 */
	BCcDataId getScoringGroupProtocolBaseConditionId();

	/**
	 * @return protocol solicitation analysis kpi id
	 */
	BCcDataId getProtocolSolicitationAnalysisKpiId();

	/**
	 * @return the car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return the zone manager sales area id
	 */
	BCcDataId getZoneManagerSalesAreaId();

	/**
	 * @return the dealer sales area id
	 */
	BCcDataId getDealerSalesAreaId();

	/**
	 * @return the dealer id
	 */
	BCcDataId getDealerId();

	/**
	 * @return the dealer person id
	 */
	BCcDataId getDealerPersonId();

	/**
	 * @return manual solicitation percent
	 */
	BigDecimal getManualProtocolSolicitationCountRatio();

	/**
	 * @return protocol solicitation count
	 */
	Integer getProtocolSolicitationCount();

	/**
	 * @return manual protocol solicitation count
	 */
	Integer getManualProtocolSolicitationCount();

	/**
	 * @return average requested discount
	 */
	BigDecimal getAverageRequestedDiscount();

	/**
	 * @return average approved discount
	 */
	BigDecimal getAverageApprovedDiscount();
}
