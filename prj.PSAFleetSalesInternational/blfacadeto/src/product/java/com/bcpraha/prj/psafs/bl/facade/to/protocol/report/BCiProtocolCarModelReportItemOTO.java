package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelReportItemOTO}
 * </p>
 * <p>
 * Description: The protocol car model report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.05.2021 11:36
 */
public interface BCiProtocolCarModelReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the car model name
	 */
	String getCarModelName();

	/**
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return the car count
	 */
	Integer getCarCount();

	/**
	 * @return the formatted valid since date
	 */
	String getValidSinceValue();

	/**
	 * @return the formatted valid until date
	 */
	String getValidUntilValue();

	/**
	 * @return return if the car model has options
	 */
	Boolean getWithOptions();

}
