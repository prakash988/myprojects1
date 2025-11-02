package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelOptionReportItemOTO}
 * </p>
 * <p>
 * Description: protocol car model option report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/16/2022 11:54 AM
 */
public interface BCiProtocolCarModelOptionReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the car model option code
	 */
	String getCarModelOptionCode();

	/**
	 * @return the car model option name
	 */
	String getCarModelOptionName();

	/**
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return the discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * @return the effective discount value
	 */
	BigDecimal getEffectiveDiscountValue();

	/**
	 * @return the symbol
	 */
	String getSymbol();
}
