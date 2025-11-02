package com.bcpraha.prj.psafs.bl.common.to.protocol.condition;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionCarModelFlatItemOTO}
 * </p>
 * <p>
 * Description: Protocol Base Condition Car Model Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 26.03.2022 14:47
 */
@BlTO
@PlTO(idProperty = "protocolBaseConditionCarModelId")
public interface BCiProtocolBaseConditionCarModelFlatItemOTO extends BCiOutputDataObject {

	/**
	 * Gets protocol base condition car model id.
	 *
	 * @return protocol base condition car model ID
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return the protocol base condition car model transaction id
	 */
	BCcDataId getProtocolBaseConditionCarModelTransactionId();

	/**
	 * Gets car model id.
	 *
	 * @return car model ID
	 */
	BCcDataId getCarModelId();

	/**
	 * Gets car model code.
	 *
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * Gets car model name.
	 *
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * Gets default discount.
	 *
	 * @return default discount
	 */
	BigDecimal getDefaultDiscount();

	/**
	 * Gets original default discount.
	 *
	 * @return the original default discount
	 */
	BigDecimal getOriginalDefaultDiscount();

	/**
	 * Gets modified default discount.
	 *
	 * @return the modified default discount
	 */
	BigDecimal getModifiedDefaultDiscount();

	/**
	 * Gets default discount change date.
	 *
	 * @return the default discount change date
	 */
	Date getDefaultDiscountChangeDate();

	/**
	 * Gets default dealer rest margin.
	 *
	 * @return default dealer rest margin
	 */
	BigDecimal getDefaultDealerRestMargin();

	/**
	 * Gets original default dealer rest margin.
	 *
	 * @return the original default dealer rest margin
	 */
	BigDecimal getOriginalDefaultDealerRestMargin();

	/**
	 * Gets modified default dealer rest margin.
	 *
	 * @return the modified default dealer rest margin
	 */
	BigDecimal getModifiedDefaultDealerRestMargin();

	/**
	 * Gets default dealer rest margin change date.
	 *
	 * @return the default dealer rest margin change date
	 */
	Date getDefaultDealerRestMarginChangeDate();

	/**
	 * Gets default dealer rest margin amount.
	 *
	 * @return default dealer rest margin amount
	 */
	BigDecimal getDefaultDealerRestMarginAmount();

	/**
	 * Gets original default dealer rest margin amount.
	 *
	 * @return the original default dealer rest margin amount
	 */
	BigDecimal getOriginalDefaultDealerRestMarginAmount();

	/**
	 * Gets modified default dealer rest margin amount.
	 *
	 * @return the modified default dealer rest margin amount
	 */
	BigDecimal getModifiedDefaultDealerRestMarginAmount();

	/**
	 * Gets default dealer rest margin amount change date.
	 *
	 * @return the default dealer rest margin amount change date
	 */
	Date getDefaultDealerRestMarginAmountChangeDate();

	/**
	 * Gets default car model version id.
	 *
	 * @return default car model version ID
	 */
	BCcDataId getDefaultCarModelVersionId();

	/**
	 * Gets default lcdv code.
	 *
	 * @return default LCDV code
	 */
	String getDefaultCarModelVersionCode();

	/**
	 * Gets default car model version name.
	 *
	 * @return default car model version name
	 */
	String getDefaultCarModelVersionName();

	/**
	 * Gets change date.
	 *
	 * @return the change date for the whole record (cell values might contain their specific change dates...)
	 */
	Date getChangeDate();

	/**
	 * @return sort order
	 */
	Integer getSortOrder();

}
