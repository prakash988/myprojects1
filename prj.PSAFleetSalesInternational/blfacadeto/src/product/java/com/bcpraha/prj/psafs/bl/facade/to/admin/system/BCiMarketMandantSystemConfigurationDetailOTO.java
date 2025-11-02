package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import java.math.BigDecimal;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiMarketMandantSystemConfigurationDetailOTO}
 * </p>
 * <p>
 * Description: market mandant system configuration detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 26.10.2022 11:35
 */
@PlTO
@BlTO
public interface BCiMarketMandantSystemConfigurationDetailOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * @return system configuration id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_NULLABLE)
	BCcDataId getSystemConfigurationId();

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
	@Nullable(value = BCcgTOConstraintMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFITABILITY_STUDY_PROGRESS_DURATION_IN_MINUTES_NULLABLE)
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
	@Nullable(value = BCcgTOConstraintMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.FINANCIAL_APPROVAL_OPINION_AUTHORIZATION_EXPIRATION_IN_HOURS_NULLABLE)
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

	/**
	 * Gets ft export terminated protocols threshold in months.
	 *
	 * @return ft export terminated protocols threshold in months
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.FT_EXPORT_TERMINATED_PROTOCOLS_THRESHOLD_IN_MONTHS_NULLABLE)
	Integer getFtExportTerminatedProtocolsThresholdInMonths();

	/**
	 * Gets isScoringToolSupported
	 *
	 * @return isScoringToolSupported
	 */
	boolean isScoringToolSupported();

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

	/**
	 * gets list of Actor Types that can potentially be used to manage Central Accounts
	 *
	 * @return list of Actor Types
	 */
	List<String> getCentralAccountActorTypeList();

	/* Field permissions */

	/**
	 * @return field permission level for the "IsProtocolManagementSupported" field
	 */
	BCnPermissionLevel getIsProtocolManagementSupportedFieldPermissionLevel();

	/**
	 * @return is financial approval supported field permission level
	 */
	BCnPermissionLevel getIsFinancialApprovalSupportedFieldPermissionLevel();

	/**
	 * @return is profitability study mandatory for financial approval field permission level
	 */
	BCnPermissionLevel getIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel();

	/**
	 * @return financial approval opinion authorization expiration in hours field permission level
	 */
	BCnPermissionLevel getFinancialApprovalOpinionAuthorizationExpirationInHoursFieldPermissionLevel();

	/**
	 * @return is passenger car supported field permission level
	 */
	BCnPermissionLevel getIsPassengerCarSupportedFieldPermissionLevel();

	/**
	 * @return is commercial car supported field permission level
	 */
	BCnPermissionLevel getIsCommercialCarSupportedFieldPermissionLevel();

	/**
	 * @return ft export terminated protocols threshold in months field permission level
	 */
	BCnPermissionLevel getFtExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevel();

	/**
	 * @return is scoring tool supported permission level
	 */
	BCnPermissionLevel getIsScoringToolSupportedFieldPermissionLevel();

	/**
	 * @return is scoring tool supported for all dealers Permission Level
	 */
	BCnPermissionLevel getIsScoringToolSupportedForAllDealersFieldPermissionLevel();

	/**
	 * @return permission level for max automatic solicitation carpool difference
	 */
	BCnPermissionLevel getMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel();

	/**
	 * @return permission level for max automatic solicitation carpool car count ration
	 */
	BCnPermissionLevel getMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel();

	/**
	 * @return permission level for min automatic solicitation car count
	 */
	BCnPermissionLevel getMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel();

	/**
	 * @return permission level for central account actor type
	 */
	BCnPermissionLevel getCentralAccountActorTypeFieldPermissionLevel();

	/* Action permissions */

	/**
	 * Indicates whether market mandant system configuration can be modified or not
	 *
	 * @return permission level for the market mandant system configuration modification
	 */
	BCnPermissionLevel getMarketMandantSystemConfigurationModificationPermissionLevel();

}
