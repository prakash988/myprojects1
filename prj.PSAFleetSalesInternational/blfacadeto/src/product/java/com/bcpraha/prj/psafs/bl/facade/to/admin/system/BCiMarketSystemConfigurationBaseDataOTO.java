package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import java.util.List;

import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiMarketSystemConfigurationBaseDataOTO}
 * </p>
 * <p>
 * Description: Market system configuration base data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.11.2022 15:04
 */
@PlTO
@BlTO
public interface BCiMarketSystemConfigurationBaseDataOTO extends BCiMarketContextAwareOTO, BCiVersionable {

	/**
	 * Gets market id.
	 *
	 * @return the market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * Gets market code.
	 *
	 * @return market code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_CODE_NULLABLE)
	String getMarketCode();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_NAME_NULLABLE)
	String getMarketName();

	/**
	 * Gets nsc name.
	 *
	 * @return nsc name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.NSC_NAME_NULLABLE)
	String getNscName();

	/**
	 * Gets preferred language.
	 *
	 * @return preferred language
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPreferredLanguage();

	/**
	 * Gets currency.
	 *
	 * @return currency
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.CURRENCY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCurrency();

	/**
	 * Gets time zone.
	 *
	 * @return time zone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.TIME_ZONE_NULLABLE)
	String getTimeZone();

	/**
	 * Gets distance unit type.
	 *
	 * @return distance unit type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.DISTANCE_UNIT_TYPE_NULLABLE)
	BCnDistanceUnitType getDistanceUnitType();

	/**
	 * Gets is Ds Rrdi shared with Citroen.
	 *
	 * @return is Ds Rrdi shared with Citroen
	 */
	boolean isDsRrdiSharedWithCitroen();

	/**
	 * @return is protocol accounting definition ds mandant code independent on citroen
	 */
	boolean isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen();

	/**
	 * Gets customer national ident type.
	 *
	 * @return customer national ident type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_TYPE_NULLABLE)
	String getCustomerNationalIdentType();

	/**
	 * Gets customer national ident name.
	 *
	 * @return customer national ident name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_NAME_LENGTH)
	String getCustomerNationalIdentName();

	/**
	 * Gets protocol remaining days threshold.
	 *
	 * @return protocol remaining days threshold
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.PROTOCOL_REMAINING_DAYS_THRESHOLD_NULLABLE)
	Integer getProtocolRemainingDaysThreshold();

	/**
	 * Gets customer without protocol in days.
	 *
	 * @return customer without protocol in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.CUSTOMER_WITHOUT_PROTOCOL_IN_DAYS_NULLABLE)
	Integer getCustomerWithoutProtocolInDays();

	/**
	 * @return short Term solicitation analysis in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.SHORT_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE)
	@Min(1)
	Integer getShortTermSolicitationAnalysisInDays();

	/**
	 * @return long term solicitation analysis in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.LONG_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE)
	@Min(1)
	Integer getLongTermSolicitationAnalysisInDays();

	/**
	 * @return scoring points validity in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.SCORING_POINTS_VALIDITY_IN_DAYS_NULLABLE)
	@Min(1)
	Integer getScoringPointsValidityInDays();

	/**
	 * @return is scoring tool protocol solicitation document mandatory
	 */
	boolean isScoringToolProtocolSolicitationDocumentMandatory();

	/**
	 * Gets is C1st customer management supported.
	 *
	 * @return is C1st customer management supported
	 */
	boolean isC1stCustomerManagementSupported();

	/**
	 * Gets is protocol management supported.
	 *
	 * @return is protocol management supported
	 */
	boolean isProtocolManagementSupported();

	/**
	 * @return is multi mandant protocol creation supported
	 */
	boolean isMultiMandantProtocolCreationSupported();

	/**
	 * @return is default discount generated in protocol solicitation
	 */
	boolean isDefaultDiscountGeneratedInProtocolSolicitation();

	/**
	 * Gets is financial approval supported.
	 *
	 * @return is financial approval supported
	 */
	boolean isFinancialApprovalSupported();

	/**
	 * Gets is alphanumeric zip code supported.
	 *
	 * @return is alphanumeric zip code supported
	 */
	boolean isAlphanumericZipCodeSupported();

	/**
	 * Gets is Dvla supported.
	 *
	 * @return is Dvla supported
	 */
	boolean isDvlaSupported();

	/**
	 * Gets is cap reference supported.
	 *
	 * @return is cap reference supported
	 */
	boolean isCapReferenceSupported();

	/**
	 * Gets is login enabled.
	 *
	 * @return is login enabled
	 */
	boolean isLoginEnabled();

	/**
	 * @return mandant list
	 */
	List<BCnMandant> getMandantList();

	/**
	 * @return country list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getCountryList();


	/* Field permission */

	/**
	 * @return field permission level for the "preferred language" field
	 */
	BCnPermissionLevel getPreferredLanguageFieldPermissionLevel();

	/**
	 * @return field permission level for the "DistanceUnit" field
	 */
	BCnPermissionLevel getDistanceUnitTypeFieldPermissionLevel();

	/**
	 * @return field permission for the "is protocol accounting definition ds mandant code shared independent on citroen" field
	 */
	BCnPermissionLevel getIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermission();

	/**
	 * @return field permission level for the "CustomerNationalIdentName" field
	 */
	BCnPermissionLevel getCustomerNationalIdentNameFieldPermissionLevel();

	/**
	 * @return field permission level for the "ProtocolRemainingDaysThreshold" field
	 */
	BCnPermissionLevel getProtocolRemainingDaysThresholdFieldPermissionLevel();

	/**
	 * @return field permission level for the "CustomerWithoutProtocolInDays" field
	 */
	BCnPermissionLevel getCustomerWithoutProtocolInDaysFieldPermissionLevel();

	/**
	 * @return field permission level for the short term solicitation analysis in days
	 */
	BCnPermissionLevel getShortTermSolicitationAnalysisInDaysFieldPermissionLevel();

	/**
	 * @return field permission level for the long term solicitation analysis in days
	 */
	BCnPermissionLevel getLongTermSolicitationAnalysisInDaysFieldPermissionLevel();

	/**
	 * @return field permission level for the scoring points validity in ays
	 */
	BCnPermissionLevel getScoringPointsValidityInDaysFieldPermissionLevel();

	/**
	 * @return is scoring tool protocol solicitation document mandatory field permission level
	 */
	BCnPermissionLevel getIsScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel();

	/**
	 * @return field permission level for the "IsProtocolManagementSupported" field
	 */
	BCnPermissionLevel getIsProtocolManagementSupportedFieldPermissionLevel();

	/**
	 * @return is customer protocol mass creation supported field permission level
	 */
	BCnPermissionLevel getIsMultiMandantProtocolCreationSupportedFieldPermissionLevel();

	/**
	 * @return is default discount generated in protocol solicitation field permission level
	 */
	BCnPermissionLevel getIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel();

	/**
	 * @return field permission level for the "IsFinancialApprovalSupported" field
	 */
	BCnPermissionLevel getIsFinancialApprovalSupportedFieldPermissionLevel();

	/**
	 * @return field permission level for the "IsAlphanumericZipCodeSupported" field
	 */
	BCnPermissionLevel getIsAlphanumericZipCodeSupportedFieldPermissionLevel();

	/**
	 * @return field permission level for the "IsDvlaSupported" field
	 */
	BCnPermissionLevel getIsDvlaSupportedFieldPermissionLevel();

	/**
	 * @return field permission level for the "IsCapReferenceSupported" field
	 */
	BCnPermissionLevel getIsCapReferenceSupportedFieldPermissionLevel();

	/**
	 * @return is login enabled field permission level
	 */
	BCnPermissionLevel getIsLoginEnabledFieldPermissionLevel();

	/* Action permissions */

	/**
	 * Indicates whether market system configuration can be modified or not
	 *
	 * @return permission level for the market system configuration modification
	 */
	BCnPermissionLevel getMarketSystemConfigurationModificationPermissionLevel();

}
