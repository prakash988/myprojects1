package com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyCarModelDetailOTO}
 * </p>
 * <p>
 * Description: Profitability study car model detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.01.2022 15:31
 */
@PlTO
public interface BCiProfitabilityStudyCarModelDetailOTO extends BCiOutputDataObject {

	/**
	 * @return profitability study car model id
	 */
	BCcDataId getProfitabilityStudyCarModelId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return currency symbol
	 */
	String getCurrencySymbol();

	/**
	 * @return distance unit type
	 */
	BCnDistanceUnitType getDistanceUnitType();

	/**
	 * Gets estimated rbcv percentage.
	 *
	 * @return the estimated rbcv percentage
	 */
	BigDecimal getEstimatedRbcvPerCarPercentage();

	/**
	 * Gets estimated rbcv per car.
	 *
	 * @return the estimated rbcv per car amount
	 */
	BigDecimal getEstimatedRbcvPerCarAmount();

	/**
	 * Gets targeted rbcv per car amount.
	 *
	 * @return targeted rbcv per car amount
	 */
	BigDecimal getTargetedRbcvPerCarAmount();

	/**
	 * Gets f2m rest margin.
	 *
	 * @return f2m rest margin
	 */
	BigDecimal getF2mRestMargin();

	/**
	 * Gets f2m rest margin amount.
	 *
	 * @return f2m rest margin amount
	 */
	BigDecimal getF2mRestMarginAmount();

	/* Buyback */

	/**
	 * Gets minimal retention in months.
	 *
	 * @return minimal retention in months
	 */
	Integer getMinimalRetentionInMonths();

	/**
	 * Gets maximal mileage.
	 *
	 * @return maximal mileage
	 */
	Integer getMaximalMileage();

	/**
	 * Gets residual value.
	 *
	 * @return the residual value
	 */
	BigDecimal getResidualValuePercentage();

	/**
	 * Gets specific degradation.
	 *
	 * @return the specific degradation
	 */
	BigDecimal getSpecificDegradation();

	/**
	 * Gets originally forecasted price.
	 *
	 * @return the originally forecasted price
	 */
	BigDecimal getOriginallyForecastedPrice();

	/**
	 * Gets provision amount.
	 *
	 * @return the provision amount
	 */
	BigDecimal getProvisionAmount();

	/**
	 * Gets provision percentage.
	 *
	 * @return the provision percentage
	 */
	BigDecimal getProvisionPercentage();

	/* Miscellaneous */

	/**
	 * Gets subsiding of financing rate.
	 *
	 * @return the subsiding of financing rate
	 */
	BigDecimal getSubsidingOfFinancingRate();

	/**
	 * Gets service contract maintenance.
	 *
	 * @return the service contract maintenance
	 */
	BigDecimal getServiceContractMaintenanceAmount();

	/**
	 * Gets warranty conditions.
	 *
	 * @return the warranty conditions
	 */
	BigDecimal getWarrantyConditionsAmount();

	/**
	 * Gets other subsidiary bonus percentage.
	 *
	 * @return the other subsidiary bonus percentage
	 */
	BigDecimal getOtherSubsidiaryBonusPercentage();

	/**
	 * Gets other subsidiary bonus amount.
	 *
	 * @return the other subsidiary bonus amount
	 */
	BigDecimal getOtherSubsidiaryBonusAmount();

	/**
	 * Gets performance prime percentage.
	 *
	 * @return the performance prime percentage
	 */
	BigDecimal getPerformancePrimePercentage();

	/**
	 * Gets performance prime amount.
	 *
	 * @return the performance prime amount
	 */
	BigDecimal getPerformancePrimeAmount();

	/**
	 * Gets transportation cost.
	 *
	 * @return the transportation cost
	 */
	BigDecimal getTransportationCost();

	/* Varied Price */

	/**
	 * Gets varied price.
	 *
	 * @return the varied price
	 */
	BigDecimal getVariedPrice();

	/**
	 * Gets varied price discount.
	 *
	 * @return the varied price discount
	 */
	BigDecimal getVariedPriceDiscount();

	/**
	 * Gets varied price discount amount.
	 *
	 * @return the varied price discount amount
	 */
	BigDecimal getVariedPriceDiscountAmount();

}
