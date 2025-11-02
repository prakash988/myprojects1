package com.bcpraha.prj.psafs.bl.common.to.protocol.report;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: Report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 11:44
 */
public interface BCiProtocolBaseConditionTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model code
	 */
	@NotNull
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	@NotNull
	String getCarModelName();

	/**
	 * @return the action code connected to the car model. It has to be NULL in case {@link BCiProtocolBaseConditionTemplateReportDataOTO#isDataIncluded()} false
	 */
	String getActionCode();

	/**
	 * @return the discount
	 */
	@NotNull
	BigDecimal getDiscount();

	/**
	 * @return dealer rest margin %
	 */
	BigDecimal getDealerRestMargin();

	/**
	 * @return dealer rest margin amount
	 */
	BigDecimal getDealerRestMarginAmount();

}
