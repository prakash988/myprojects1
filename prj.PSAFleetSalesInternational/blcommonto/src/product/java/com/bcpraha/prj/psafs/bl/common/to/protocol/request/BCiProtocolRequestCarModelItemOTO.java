package com.bcpraha.prj.psafs.bl.common.to.protocol.request;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelItemOTO}
 * </p>
 * <p>
 * Description: protocol request car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 11:10 AM
 */
@BlTO
@PlTO(idProperty = "protocolRequestCarModelId")
public interface BCiProtocolRequestCarModelItemOTO extends BCiOutputDataObject {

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
	 * @return the car model warning flag
	 */
	boolean isCarModelWarning();

	/**
	 * @return current car count
	 */
	Integer getCurrentCarCount();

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
	 * @return the "valid until" warning flag
	 */
	boolean isValidUntilWarning();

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
	 * @return the "requested car count" warning flag
	 */
	boolean isRequestedCarCountWarning();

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
	 * @return the "default discount" warning flag
	 */
	boolean isDefaultDiscountWarning();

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
	boolean isProfitabilityStudyCarModelExists();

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
	String getCurrencySymbol();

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
	 * @return the permission level for car model assignment viewing
	 */
	BCnPermissionLevel getCarModelVersionAssignmentViewingPermissionLevel();

	/**
	 * @return the permission level for car model assignment modification
	 */
	BCnPermissionLevel getCarModelVersionAssignmentModificationPermissionLevel();

	/**
	 * @return the permission level for car model assignment viewing
	 */
	BCnPermissionLevel getCarModelOptionAssignmentViewingPermissionLevel();

	/**
	 * @return the permission level for car model assignment modification
	 */
	BCnPermissionLevel getCarModelOptionAssignmentModificationPermissionLevel();

	/**
	 * @return the permission level for car model profitability study data viewing
	 */
	BCnPermissionLevel getProtocolRequestCarModelProfitabilityStudyDataViewingPermissionLevel();

	/**
	 * @return car model replacing permission level
	 */
	BCnPermissionLevel getCarModelReplacingPermissionLevel();

	/**
	 * @return car model modification permission level
	 */
	BCnPermissionLevel getCarModelModificationPermissionLevel();

	/**
	 * @return protocol request car model modification permission level
	 */
	BCnPermissionLevel getProtocolRequestCarModelModificationPermissionLevel();

	/**
	 * @return protocol request car model state switching permission level
	 */
	BCnPermissionLevel getProtocolRequestCarModelStateSwitchingPermissionLevel();

	/**
	 * @return protocol request car model resetting permission level
	 */
	BCnPermissionLevel getProtocolRequestCarModelResettingPermissionLevel();

	/**
	 * @return the change timestamp
	 */
	Long getChangeTimestamp();

}
