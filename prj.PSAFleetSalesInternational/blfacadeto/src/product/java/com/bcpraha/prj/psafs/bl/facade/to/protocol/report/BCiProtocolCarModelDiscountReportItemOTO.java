package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import java.math.BigDecimal;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelDiscountReportItemOTO}
 * </p>
 * <p>
 * Description: protocol option car model report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/16/2022 11:43 AM
 */
public interface BCiProtocolCarModelDiscountReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the car model name
	 */
	String getCarModelName();

	/**
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return is discount with options
	 */
	Boolean getIsDiscountWithOptions();

	/**
	 * @return the list of protocol car model option
	 */
	List<BCiProtocolCarModelOptionReportItemOTO> getProtocolCarModelOptionList();
}
