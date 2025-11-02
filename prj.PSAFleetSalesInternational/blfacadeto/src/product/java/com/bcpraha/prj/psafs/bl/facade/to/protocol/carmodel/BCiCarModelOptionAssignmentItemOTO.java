package com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBooleanCellValueOTO;

/**
 * <p>
 * Title: {@link BCiCarModelOptionAssignmentItemOTO}
 * </p>
 * <p>
 * Description: car model option assignment item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.11.2021 11:55
 */
@PlTO(idProperty = "carModelOptionId")
@BlTO
public interface BCiCarModelOptionAssignmentItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model option id
	 */
	BCcDataId getCarModelOptionId();

	/**
	 * @return the car model option code
	 */
	String getCarModelOptionCode();

	/**
	 * @return the car model option name
	 */
	String getCarModelOptionName();

	/**
	 * @return the car model option category name
	 */
	String getCarModelOptionCategoryName();

	/**
	 * @return the car model option type
	 */
	BCnCarModelOptionType getCarModelOptionType();

	/**
	 * @return the minimal price
	 */
	BigDecimal getMinimalPrice();

	/**
	 * @return the maximal price
	 */
	BigDecimal getMaximalPrice();

	/**
	 * @return <code>true</code> if the item is selected in the grid
	 */
	BCiBooleanCellValueOTO getIsSelected();

	/**
	 * Gets discount.
	 *
	 * @return the discount
	 */
	BCiBigDecimalCellValueOTO getDiscount();

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	BCiBigDecimalCellValueOTO getDiscountAmount();

	/**
	 * @return the change timestamp for the whole record (cell values might contains their specific timestamps...)
	 */
	Long getChangeTimestamp();

}
