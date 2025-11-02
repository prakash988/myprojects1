package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalValidationResultOTO}
 * </p>
 * <p>
 * Description: Financial approval validation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.06.2022 9:24
 */
@PlTO
public interface BCiFinancialApprovalValidationResultOTO extends BCiOutputDataObject {

	/**
	 * @return requested total car count
	 */
	Integer getRequestedTotalCarCount();

	/**
	 * @return the bev percentage
	 */
	Integer getIceCarCount();

	/**
	 * @return the bev percentage
	 */
	BigDecimal getBevPercentage();

	/**
	 * @return the bev car count
	 */
	Integer getBevCarCount();

	/**
	 * @return the phev percentage
	 */
	BigDecimal getPhevPercentage();

	/**
	 * @return the phev car count
	 */
	Integer getPhevCarCount();

	/**
	 * @return the additional free to move margin
	 */
	BigDecimal getAdditionalF2mMargin();

	/* Buy back */

	/**
	 * @return the get average monthly holding cost
	 */
	BigDecimal getAverageMonthlyHoldingCost();

	/**
	 * @return the envisaged return since
	 */
	Date getEnvisagedReturnSince();

	/**
	 * @return the envisaged return until
	 */
	Date getEnvisagedReturnUntil();

	/**
	 * @return the maximal mileage
	 */
	Integer getMaximalMileage();

	/**
	 * @return the minimal retention in months
	 */
	Integer getMinimalRetentionInMonths();

	/* Field permissions */

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getAdditionalF2mMarginFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getAverageMonthlyHoldingCostFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getEnvisagedReturnFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getMaximalMileageFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getMinimalRetentionInMonthsFieldPermissionLevel();

}
