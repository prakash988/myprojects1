package com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel;

import java.math.BigDecimal;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;

/**
 * <p>
 * Title: {@link BCiCarModelOptionAssignmentDetailOTO}
 * </p>
 * <p>
 * Description: Car model option assignment detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.11.2021 15:31
 */
@PlTO
public interface BCiCarModelOptionAssignmentDetailOTO extends BCiOutputDataObject {

	/**
	 * @return car model option assignment transaction id
	 */
	BCcDataId getCarModelOptionAssignmentTransactionId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model option count
	 */
	Integer getCarModelOptionCount();

	/**
	 * @return car line
	 */
	String getCarLineCode();

	/**
	 * @return discount type
	 */
	BCnDiscountType getDiscountType();

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * @return currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * @return summary data
	 */
	@Valid
	BCiCarModelOptionAssignmentSummaryDataOTO getSummaryData();

	/**
	 * @return the permission level for showing the protocol car model option list
	 */
	BCnPermissionLevel getViewCarModelOptionAssignmentListPermissionLevel();

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getCarModelOptionAssignmentModificationPermissionLevel();

}
