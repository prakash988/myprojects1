package com.bcpraha.prj.psafs.bl.common.to.protocol.request;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelFlatItemOTO}
 * </p>
 * <p>
 * Description: protocol request car model flat item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/24/2020 5:23 PM
 */
@BlTO
@PlTO(idProperty = "protocolRequestCarModelId")
public interface BCiProtocolRequestCarModelFlatItemOTO extends BCiOutputDataObject {
	/**
	 * @return protocol request car model id
	 */
	BCcDataId getProtocolRequestCarModelId();

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return protocol request car model code
	 */
	String getProtocolRequestCarModelCode();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return current car count
	 */
	Integer getCurrentCarCount();

	/**
	 * @return current discount type
	 */
	BCnDiscountType getCurrentDiscountType();

	/**
	 * @return current discount
	 */
	BigDecimal getCurrentDiscount();

	/**
	 * @return original valid since
	 */
	Date getOriginalValidSince();

	/**
	 * @return original valid until
	 */
	Date getOriginalValidUntil();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return transform type
	 */
	BCnProtocolRequestTransformType getTransformType();

	/**
	 * @return original requested car count
	 */
	Integer getOriginalRequestedCarCount();

	/**
	 * @return original requested discount
	 */
	BigDecimal getOriginalRequestedDiscount();

	/**
	 * @return requested car count
	 */
	Integer getRequestedCarCount();

	/**
	 * @return requested discount type
	 */
	BCnDiscountType getRequestedDiscountType();

	/**
	 * @return requested discount
	 */
	BigDecimal getRequestedDiscount();

	/**
	 * @return requested discount amount
	 */
	BigDecimal getRequestedDiscountAmount();

	/**
	 * @return default discount
	 */
	BigDecimal getDefaultDiscount();

	/**
	 * @return requested dealer rest margin
	 */
	BigDecimal getRequestedDealerRestMargin();

	/**
	 * @return requested dealer rest margin amount
	 */
	BigDecimal getRequestedDealerRestMarginAmount();

	/**
	 * @return comment
	 */
	String getComment();

	/**
	 * @return the fleetSalesInconsistency
	 */
	Boolean getIsFleetSalesInconsistency();

	/**
	 * @return the profleetsInconsistency
	 */
	Boolean getIsProfleetsInconsistency();

	/**
	 * @return is profitability study car model exists
	 */
	Boolean getProfitabilityStudyCarModelExists();

	/**
	 * Gets estimated rbcv percentage.
	 *
	 * @return the estimated rbcv percentage
	 */
	BigDecimal getEstimatedRbcvPercentage();

	/**
	 * Gets estimated rbcv per car.
	 *
	 * @return the estimated rbcv per car
	 */
	BigDecimal getEstimatedRbcvPerCar();

	/**
	 * @return the profitability study currency symbol
	 */
	String getProfitabilityStudyCurrencySymbol();

	/**
	 * @return car model version count
	 */
	Integer getCarModelVersionCount();

	/**
	 * @return protocol request car model version count
	 */
	Integer getProtocolRequestCarModelVersionCount();

	/**
	 * @return car model option count
	 */
	Integer getCarModelOptionCount();

	/**
	 * @return protocol request car model option count
	 */
	Integer getProtocolRequestCarModelOptionCount();

	/**
	 * @return state
	 */
	BCnProtocolRequestCarModelState getState();

	/**
	 * @return the change date for the whole record (cell values might contain their specific change dates...)
	 */
	Date getChangeDate();
}
