package com.bcpraha.prj.psafs.bl.common.to.protocol.discount;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiDiscountTypeCellValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelItemOTO}
 * </p>
 * <p>
 * Description: Protocol car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21.10.2020 21:23
 */
@BlTO
@PlTO(idProperty = "protocolCarModelId")
public interface BCiProtocolCarModelItemOTO extends BCiOutputDataObject {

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
	BCiIntegerCellValueOTO getCarCount();

	/**
	 * @return discount
	 */
	BCiBigDecimalCellValueOTO getDiscount();

	/**
	 * @return discount type
	 */
	BCiDiscountTypeCellValueOTO getDiscountType();

	/**
	 * @return dealer rest margin
	 */
	BCiBigDecimalCellValueOTO getDealerRestMargin();

	/**
	 * @return dealer rest margin
	 */
	BCiBigDecimalCellValueOTO getDealerRestMarginAmount();

	/**
	 * @return car model comment
	 */
	BCiStringCellValueOTO getCarModelComment();

	/**
	 * @return premium comment
	 */
	BCiStringCellValueOTO getPremiumComment();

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
	 * @return discount amount
	 */
	BigDecimal getDiscountAmount();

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
	 * @return the requestCount
	 */
	Integer getRequestCount();

	/**
	 * @return the permission level for car model viewing (car model detail)
	 */
	BCnPermissionLevel getCarModelViewingPermissionLevel();

	/**
	 * @return the permission level for car model modification
	 */
	BCnPermissionLevel getCarModelModificationPermissionLevel();

	/**
	 * @return the permission level for car model removing
	 */
	BCnPermissionLevel getCarModelRemovingPermissionLevel();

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
	BCnPermissionLevel getProtocolCarModelProfitabilityStudyDataViewingPermissionLevel();

	/**
	 * @return the change timestamp for the whole record (cell values might contains their specific timestamps...)
	 */
	Long getChangeTimestamp();

}
