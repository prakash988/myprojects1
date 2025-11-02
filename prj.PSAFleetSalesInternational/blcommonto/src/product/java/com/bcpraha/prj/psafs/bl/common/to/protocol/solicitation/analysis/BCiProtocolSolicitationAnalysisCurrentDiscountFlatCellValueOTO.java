package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis default discount flat cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 11:19
 */
@BlTO
public interface BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO extends BCiOutputDataObject {

	/**
	 * @return the protocol base condition car model id
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return the protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return the car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return the default discount
	 */
	BigDecimal getDefaultDiscount();
}
