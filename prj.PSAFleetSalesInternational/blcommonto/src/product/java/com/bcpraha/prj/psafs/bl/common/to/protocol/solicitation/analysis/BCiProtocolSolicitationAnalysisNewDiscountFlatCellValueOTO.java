package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis new discount flat cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 13:12
 */
@BlTO
public interface BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO extends BCiOutputDataObject {

	/**
	 * @return scoring group protocol type id
	 */
	BCcDataId getScoringGroupProtocolTypeId();

	/**
	 * @return the car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return original discount (value in previous base conditions)
	 */
	BigDecimal getOriginalDiscount();

	/**
	 * @return change date
	 */
	Date getChangeDate();
}
