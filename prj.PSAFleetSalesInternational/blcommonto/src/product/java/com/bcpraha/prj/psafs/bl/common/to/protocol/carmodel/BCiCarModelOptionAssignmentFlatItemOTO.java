package com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;

/**
 * <p>
 * Title: {@link BCiCarModelOptionAssignmentFlatItemOTO}
 * </p>
 * <p>
 * Description: Car model option assignment item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.11.2021 15:33
 */
@BlTO
public interface BCiCarModelOptionAssignmentFlatItemOTO extends BCiOutputDataObject {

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
	Boolean getIsSelected();

	/**
	 * @return original isSelected
	 */
	Boolean getOriginalIsSelected();

	/**
	 * @return modified isSelected
	 */
	Boolean getModifiedIsSelected();

	/**
	 * @return isSelected change date
	 */
	Date getIsSelectedChangeDate();

	/**
	 * Gets discount.
	 *
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return original discount
	 */
	BigDecimal getOriginalDiscount();

	/**
	 * @return original discount
	 */
	BigDecimal getModifiedDiscount();

	/**
	 * @return discount change date
	 */
	Date getDiscountChangeDate();

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * @return original discount amount
	 */
	BigDecimal getOriginalDiscountAmount();

	/**
	 * @return original discount amount
	 */
	BigDecimal getModifiedDiscountAmount();

	/**
	 * @return discount amount change date
	 */
	Date getDiscountAmountChangeDate();

	/**
	 * @return the change date for the whole record
	 */
	Date getChangeDate();

}
