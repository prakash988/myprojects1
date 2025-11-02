package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisSourceDataItemOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis source data item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.11.2023 9:58
 */
@BlTO
public interface BCiProtocolSolicitationAnalysisSourceDataItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol base condition car model id
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return dealer sales area id
	 */
	BCcDataId getDealerSalesAreaId();

	/**
	 * @return zone manager sales area id
	 */
	BCcDataId getZoneManagerSalesAreaId();

	/**
	 * @return dealer id
	 */
	BCcDataId getDealerId();

	/**
	 * @return dealer person id
	 */
	BCcDataId getDealerPersonId();

	/**
	 * @return protocol solicitation count
	 */
	Integer getProtocolSolicitationCount();

	/**
	 * @return manual protocol solicitation count
	 */
	Integer getManualProtocolSolicitationCount();

	/**
	 * @return total requested discount
	 */
	BigDecimal getTotalRequestedDiscount();

	/**
	 * @return total approved discount
	 */
	BigDecimal getTotalApprovedDiscount();

}
