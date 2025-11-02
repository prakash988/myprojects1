package com.bcpraha.prj.psafs.bl.common.to.protocol.discount;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelFlatItemOTO}
 * </p>
 * <p>
 * Description: Protocol car model flat item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.10.2020 19:27
 */
@BlTO
@PlTO(idProperty = "protocolCarModelId")
public interface BCiProtocolCarModelFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol car model id
	 */
	BCcDataId getProtocolCarModelId();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return the protocolBaseConditionCarModelId
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return the protocol car model transaction id
	 */
	BCcDataId getProtocolCarModelTransactionId();

	/**
	 * @return the protocolCarModelCode
	 */
	String getProtocolCarModelCode();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return the state
	 */
	BCnDataLifecycleState getState();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return lcdv code
	 */
	String getCarModelVersionCode();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return original car count
	 */
	Integer getOriginalCarCount();

	/**
	 * @return modified car count
	 */
	Integer getModifiedCarCount();

	/**
	 * @return car count change date
	 */
	Date getCarCountChangeDate();

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * @return original discount
	 */
	BigDecimal getOriginalDiscount();

	/**
	 * @return modified discount
	 */
	BigDecimal getModifiedDiscount();

	/**
	 * @return discount change date
	 */
	Date getDiscountChangeDate();

	/**
	 * @return discount type
	 */
	BCnDiscountType getDiscountType();

	/**
	 * @return discount type
	 */
	BCnDiscountType getOriginalDiscountType();

	/**
	 * @return discount type
	 */
	BCnDiscountType getModifiedDiscountType();

	/**
	 * @return discount type change date
	 */
	Date getDiscountTypeChangeDate();

	/**
	 * @return dealerRestMargin
	 */
	BigDecimal getDealerRestMargin();

	/**
	 * @return original dealerRestMargin
	 */
	BigDecimal getOriginalDealerRestMargin();

	/**
	 * @return modified dealerRestMargin
	 */
	BigDecimal getModifiedDealerRestMargin();

	/**
	 * @return dealerRestMargin change date
	 */
	Date getDealerRestMarginChangeDate();

	/**
	 * @return dealerRestMarginAmount
	 */
	BigDecimal getDealerRestMarginAmount();

	/**
	 * @return original dealerRestMarginAmount
	 */
	BigDecimal getOriginalDealerRestMarginAmount();

	/**
	 * @return modified dealerRestMarginAmount
	 */
	BigDecimal getModifiedDealerRestMarginAmount();

	/**
	 * @return dealerRestMarginAmount change date
	 */
	Date getDealerRestMarginAmountChangeDate();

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
	 * @return currency symbol
	 */
	String getProfitabilityStudyCurrencySymbol();

	/**
	 * @return car model version count
	 */
	Integer getCarModelVersionCount();

	/**
	 * @return protocol car model version count
	 */
	Integer getProtocolCarModelVersionCount();

	/**
	 * @return car model option count
	 */
	Integer getCarModelOptionCount();

	/**
	 * @return protocol car model option count
	 */
	Integer getProtocolCarModelOptionCount();

	/**
	 * @return car model comment
	 */
	String getCarModelComment();

	/**
	 * @return original car model comment
	 */
	String getOriginalCarModelComment();

	/**
	 * @return modified car model comment
	 */
	String getModifiedCarModelComment();

	/**
	 * @return car model comment change date
	 */
	Date getCarModelCommentChangeDate();

	/**
	 * @return premium comment
	 */
	String getPremiumComment();

	/**
	 * @return original premium comment
	 */
	String getOriginalPremiumComment();

	/**
	 * @return modified premium comment
	 */
	String getModifiedPremiumComment();

	/**
	 * @return premium comment change date
	 */
	Date getPremiumCommentChangeDate();

	/**
	 * @return the fleetSalesInconsistency
	 */
	Boolean getIsFleetSalesInconsistency();

	/**
	 * @return the profleetsInconsistency
	 */
	Boolean getIsProfleetsInconsistency();

	/**
	 * @return the requestCount
	 */
	Integer getRequestCount();

	/**
	 * @return the change date for the whole record (cell values might contain their specific change dates...)
	 */
	Date getChangeDate();
}
