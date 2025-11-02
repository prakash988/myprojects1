package com.bcpraha.prj.psafs.bl.common.protocol;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelOptionData}
 * </p>
 * <p>
 * Description: Protocol request car model option data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.12.2021 13:21
 */
public interface BCiProtocolRequestCarModelOptionData {

	/**
	 * Gets car model option id.
	 *
	 * @return the car model option id
	 */
	BCcDataId getCarModelOptionId();

	/**
	 * Is selected boolean.
	 *
	 * @return the boolean
	 */
	Boolean getCurrentSelected();

	/**
	 * Gets current discount.
	 *
	 * @return the current discount
	 */
	BigDecimal getCurrentDiscount();

	/**
	 * Gets current discount amount.
	 *
	 * @return the current discount amount
	 */
	BigDecimal getCurrentDiscountAmount();

	/**
	 * Is selected boolean.
	 *
	 * @return the boolean
	 */
	Boolean getSelected();

	/**
	 * Gets discount.
	 *
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	Boolean getDeleted();

}
