package com.bcpraha.prj.psafs.bl.common.to.admin.system;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiMarketMandantSystemConfigurationItemOTO}
 * </p>
 * <p>
 * Description: Market mandant system configuration item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 10:29
 */
@PlTO(idProperty = "systemConfigurationId")
@BlTO
public interface BCiMarketMandantSystemConfigurationItemOTO extends BCiOutputDataObject {

	/**
	 * @return system configuration
	 */
	BCcDataId getSystemConfigurationId();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets mandant.
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/* Protocol management */

	/**
	 * Gets isProtocolManagementSupported.
	 *
	 * @return isProtocolManagementSupported
	 */
	boolean isProtocolManagementSupported();

	/**
	 * Gets isLocalProtocolAccessibleForAllDealers.
	 *
	 * @return isLocalProtocolAccessibleForAllDealers
	 */
	boolean isLocalProtocolAccessibleForAllDealers();

	/**
	 * Gets isRegularInitExportSupported.
	 *
	 * @return isRegularInitExportSupported
	 */
	boolean isRegularInitExportSupported();

	/**
	 * Gets isNationalProtocolExportedAsLocal.
	 *
	 * @return isNationalProtocolExportedAsLocal
	 */
	boolean isNationalProtocolExportedAsLocal();

	/**
	 * Gets profitabilityStudyProgressDurationInMinutes.
	 *
	 * @return the profitabilityStudyProgressDurationInMinutes
	 */
	Integer getProfitabilityStudyProgressDurationInMinutes();

	/* Financial approval management */

	/**
	 * Gets isFinancialApprovalSupported.
	 *
	 * @return isFinancialApprovalSupported
	 */
	boolean isFinancialApprovalSupported();

	/**
	 * Gets isProfitabilityStudyMandatoryForFinancialApproval.
	 *
	 * @return isProfitabilityStudyMandatoryForFinancialApproval
	 */
	boolean isProfitabilityStudyMandatoryForFinancialApproval();

	/**
	 * Gets financialApprovalOpinionAuthorizationExpirationInHours.
	 *
	 * @return the financialApprovalOpinionAuthorizationExpirationInHours
	 */
	Integer getFinancialApprovalOpinionAuthorizationExpirationInHours();

	/**
	 * Gets isPassengerCarSupported.
	 *
	 * @return isPassengerCarSupported
	 */
	boolean isPassengerCarSupported();

	/**
	 * Gets isCommercialCarSupported.
	 *
	 * @return isCommercialCarSupported
	 */
	boolean isCommercialCarSupported();

	/*  Scoring Tool */

	/**
	 * Gets isScoringToolSupported.
	 *
	 * @return isScoringToolSupported
	 */
	boolean isScoringToolSupported();

	/**
	 * Gets isScoringToolSupportedForAllDealers.
	 *
	 * @return isScoringToolSupportedForAllDealers
	 */
	boolean isScoringToolSupportedForAllDealers();

	/**
	 * Gets max Automatic Solicitation CarPools Ratio Threshold
	 *
	 * @return maxAutomaticSolicitationCarPoolsRatioThreshold
	 */
	BigDecimal getMaxAutomaticSolicitationCarPoolsRatioThreshold();

	/**
	 * Gets max Automatic Solicitation CarPool Car Count Ratio Threshold
	 *
	 * @return maxAutomaticSolicitationCarPoolCarCountRatioThreshold
	 */
	BigDecimal getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold();

	/**
	 * Gets the Minimum AutomaticSolicitationCarCountThreshold
	 *
	 * @return the minAutomaticSolicitationCarCountThreshold
	 */
	Integer getMinAutomaticSolicitationCarCountThreshold();
}
