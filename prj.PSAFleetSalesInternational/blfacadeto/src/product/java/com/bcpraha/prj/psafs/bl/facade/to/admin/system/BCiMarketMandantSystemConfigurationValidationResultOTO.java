package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiMarketMandantSystemConfigurationValidationResultOTO}
 * </p>
 * <p>
 * Description: Market mandant system configuration validation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.10.2022 11:59
 */
@PlTO
public interface BCiMarketMandantSystemConfigurationValidationResultOTO extends BCiOutputDataObject {

	/**
	 * Gets isProfitabilityStudyMandatoryForFinancialApproval.
	 *
	 * @return isProfitabilityStudyMandatoryForFinancialApproval
	 */
	boolean isProfitabilityStudyMandatoryForFinancialApproval();

	/**
	 * Gets isScoringToolSupportedForAllDealers
	 *
	 * @return isScoringToolSupportedForAllDealers
	 */
	boolean isScoringToolSupportedForAllDealers();

	/**
	 * Gets MaxAutomaticSolicitationCarPoolDifferenceThreshold
	 *
	 * @return MaxAutomaticSolicitationCarPoolDifferenceThreshold
	 */

	BigDecimal getMaxAutomaticSolicitationCarPoolsRatioThreshold();

	/**
	 * Gets MaxAutomaticSolicitationCarPoolCarCountRatio
	 *
	 * @return MaxAutomaticSolicitationCarPoolCarCountRatio
	 */

	BigDecimal getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold();

	/**
	 * Gets the Minimum AutomaticSolicitationCarCountThreshold
	 *
	 * @return the minAutomaticSolicitationCarCountThreshold
	 */
	Integer getMinAutomaticSolicitationCarCountThreshold();

	/* Field permissions */

	/**
	 * @return is profitability study mandatory for financial approval field permission level
	 */
	BCnPermissionLevel getIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel();

	/**
	 * @return is scoring tool supported for all dealers Permission Level
	 */
	BCnPermissionLevel getIsScoringToolSupportedForAllDealersFieldPermissionLevel();

	/**
	 * @return permission level for max automatic solicitation carpool difference
	 */
	BCnPermissionLevel getMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel();

	/**
	 * @return permission level  for max automatic solicitation  carpool car count ration
	 */
	BCnPermissionLevel getMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel();

	/**
	 * @return permission level  for max automatic solicitation  carpool car count ration
	 */
	BCnPermissionLevel getMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel();

}
