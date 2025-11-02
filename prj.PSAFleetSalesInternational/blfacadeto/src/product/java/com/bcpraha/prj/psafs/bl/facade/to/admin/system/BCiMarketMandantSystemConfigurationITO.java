package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiMarketMandantSystemConfigurationITO}
 * </p>
 * <p>
 * Description: market mandant system configuration ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 26.10.2022 12:38
 */
@PlTO
public interface BCiMarketMandantSystemConfigurationITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets market mandant id.
	 *
	 * @return the market mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_NULLABLE)
	BCcDataId getSystemConfigurationId();

	/**
	 * Gets financialApprovalOpinionAuthorizationExpirationInHours.
	 *
	 * @return the financialApprovalOpinionAuthorizationExpirationInHours
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.FINANCIAL_APPROVAL_OPINION_AUTHORIZATION_EXPIRATION_IN_HOURS_NULLABLE)
	@Min(1)
	Integer getFinancialApprovalOpinionAuthorizationExpirationInHours();

	/**
	 * Gets is protocol management supported.
	 *
	 * @return is protocol management supported
	 */
	boolean isProtocolManagementSupported();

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

	/**
	 * Gets ft export terminated protocols threshold in months.
	 *
	 * @return ft export terminated protocols threshold in months
	 */
	Integer getFtExportTerminatedProtocolsThresholdInMonths();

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
	 * Gets max Automatic Solicitation CarPool Difference Threshold
	 *
	 * @return maxAutomaticSolicitationCarPoolDifferenceThreshold
	 */
	BigDecimal getMaxAutomaticSolicitationCarPoolsRatioThreshold();

	/**
	 * Gets max Automatic Solicitation CarPool Car Count Ratio
	 *
	 * @return maxAutomaticSolicitationCarPoolCarCountRatio
	 */
	BigDecimal getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold();

	/**
	 * Gets the Minimum AutomaticSolicitationCarCountThreshold
	 *
	 * @return the minAutomaticSolicitationCarCountThreshold
	 */
	Integer getMinAutomaticSolicitationCarCountThreshold();

	/**
	 * gets list of Actor Types that can potentially be used to manage Central Accounts
	 *
	 * @return list of Actor Types
	 */
	List<String> getCentralAccountActorTypeList();

}
