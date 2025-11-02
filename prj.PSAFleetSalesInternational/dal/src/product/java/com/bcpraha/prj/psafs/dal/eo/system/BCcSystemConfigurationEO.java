package com.bcpraha.prj.psafs.dal.eo.system;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSystemConfigurationEO}
 * </p>
 * <p>
 * Description: System configuration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 1.2.2013 19:29:58
 */
@Entity
@Table(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcSystemConfigurationEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId systemConfigurationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.OPT_IN_EMAIL_RESPONSE_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.OPT_IN_EMAIL_RESPONSE_IN_DAYS_NULLABLE)
	private Integer optInEmailResponseInDays;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IMPORTED_CAR_MODEL_SET_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IMPORTED_CAR_MODEL_SET_NAME_NULLABLE, length = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IMPORTED_CAR_MODEL_SET_NAME_LENGTH)
	private String importedCarModelSetName;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_LOCAL_PROTOCOL_ACCESSIBLE_FOR_ALL_DEALERS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_LOCAL_PROTOCOL_ACCESSIBLE_FOR_ALL_DEALERS_NULLABLE)
	private boolean isLocalProtocolAccessibleForAllDealers;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_NATIONAL_PROTOCOL_EXPORTED_AS_LOCAL_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_NATIONAL_PROTOCOL_EXPORTED_AS_LOCAL_NULLABLE)
	private boolean isNationalProtocolExportedAsLocal;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAXIMAL_MIGRATED_PROTOCOL_BASE_CONDITION_VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAXIMAL_MIGRATED_PROTOCOL_BASE_CONDITION_VALID_UNTIL_NULLABLE)
	private Date maximalMigratedProtocolBaseConditionValidUntil;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFITABILITY_STUDY_PROGRESS_DURATION_IN_MINUTES_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFITABILITY_STUDY_PROGRESS_DURATION_IN_MINUTES_NULLABLE)
	private Integer profitabilityStudyProgressDurationInMinutes;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_BONUS_ON_PRODUCTION_YEAR_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_BONUS_ON_PRODUCTION_YEAR_SUPPORTED_NULLABLE)
	private boolean isBonusOnProductionYear;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.FINANCIAL_APPROVAL_OPINION_AUTHORIZATION_EXPIRATION_IN_HOURS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.FINANCIAL_APPROVAL_OPINION_AUTHORIZATION_EXPIRATION_IN_HOURS_NULLABLE)
	private Integer financialApprovalOpinionAuthorizationExpirationInHours;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PROTOCOL_MANAGEMENT_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PROTOCOL_MANAGEMENT_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PROTOCOL_MANAGEMENT_SUPPORTED_NULLABLE)
	private boolean isProtocolManagementSupported;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_FINANCIAL_APPROVAL_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_FINANCIAL_APPROVAL_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_FINANCIAL_APPROVAL_SUPPORTED_NULLABLE)
	private boolean isFinancialApprovalSupported;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PROFITABILITY_STUDY_MANDATORY_FOR_FINANCIAL_APPROVAL_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PROFITABILITY_STUDY_MANDATORY_FOR_FINANCIAL_APPROVAL_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PROFITABILITY_STUDY_MANDATORY_FOR_FINANCIAL_APPROVAL_NULLABLE)
	private boolean isProfitabilityStudyMandatoryForFinancialApproval;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_DISCOUNT_AMOUNT_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_DISCOUNT_AMOUNT_SUPPORTED_NULLABLE)
	private boolean isDiscountAmountSupported;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_REGULAR_INIT_EXPORT_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_REGULAR_INIT_EXPORT_SUPPORTED_NULLABLE)
	private boolean isRegularInitExportSupported;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PASSENGER_CAR_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_PASSENGER_CAR_SUPPORTED_NULLABLE)
	private boolean isPassengerCarSupported;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_COMMERCIAL_CAR_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_COMMERCIAL_CAR_SUPPORTED_NULLABLE)
	private boolean isCommercialCarSupported;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.FT_EXPORT_TERMINATED_PROTOCOLS_THRESHOLD_IN_MONTHS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.FT_EXPORT_TERMINATED_PROTOCOLS_THRESHOLD_IN_MONTHS_NULLABLE)
	private Integer ftExportTerminatedProtocolsThresholdInMonths;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_SCORING_TOOL_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_SCORING_TOOL_SUPPORTED_NULLABLE)
	private boolean isScoringToolSupported;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_SCORING_TOOL_SUPPORTED_FOR_ALL_DEALERS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.IS_SCORING_TOOL_SUPPORTED_FOR_ALL_DEALERS_NULLABLE)
	private boolean isScoringToolSupportedForAllDealers;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD_PRECISION, scale = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD_SCALE)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD_NULLABLE)
	private BigDecimal maxAutomaticSolicitationCarPoolsRatioThreshold;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD_NULLABLE)
	@Numeric(precision = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD_PRECISION, scale = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD_SCALE)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD_NULLABLE)
	private BigDecimal maxAutomaticSolicitationCarPoolCarCountRatioThreshold;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MIN_AUTOMATIC_SOLICITATION_CAR_COUNT_THRESHOLD_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MIN_AUTOMATIC_SOLICITATION_CAR_COUNT_THRESHOLD_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MIN_AUTOMATIC_SOLICITATION_CAR_COUNT_THRESHOLD_NULLABLE)
	private Integer minAutomaticSolicitationCarCountThreshold;

	@OneToMany(mappedBy = BCcgEntityMetadata.CENTRAL_ACCOUNT_SYSTEM_CONFIGURATION_EO.SYSTEM_CONFIGURATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCentralAccountSystemConfigurationEO> centralAccountSystemConfigurationCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcSystemConfigurationEO}
	 */
	public BCcSystemConfigurationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSystemConfigurationId();
	}

	/**
	 * Gets system configuration id.
	 *
	 * @return the systemConfigurationId
	 */
	public BCcDataId getSystemConfigurationId() {
		return systemConfigurationId;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets opt in email response in days.
	 *
	 * @return the optInEmailResponseInDays
	 */
	public Integer getOptInEmailResponseInDays() {
		return optInEmailResponseInDays;
	}

	/**
	 * Sets opt in email response in days.
	 *
	 * @param aOptInEmailResponseInDays the optInEmailResponseInDays to set
	 */
	public void setOptInEmailResponseInDays(Integer aOptInEmailResponseInDays) {
		optInEmailResponseInDays = aOptInEmailResponseInDays;
	}

	/**
	 * Gets imported car model set name.
	 *
	 * @return the importedCarModelSetName
	 */
	public String getImportedCarModelSetName() {
		return importedCarModelSetName;
	}

	/**
	 * Sets imported car model set name.
	 *
	 * @param aImportedCarModelSetName the importedCarModelSetName
	 */
	public void setImportedCarModelSetName(String aImportedCarModelSetName) {
		importedCarModelSetName = aImportedCarModelSetName;
	}

	/**
	 * Is local protocol accessible for all dealers boolean.
	 *
	 * @return the localProtocolAccessibleForAllDealers
	 */
	public boolean isLocalProtocolAccessibleForAllDealers() {
		return isLocalProtocolAccessibleForAllDealers;
	}

	/**
	 * Sets local protocol accessible for all dealers.
	 *
	 * @param aLocalProtocolAccessibleForAllDealers the localProtocolAccessibleForAllDealers
	 */
	public void setLocalProtocolAccessibleForAllDealers(boolean aLocalProtocolAccessibleForAllDealers) {
		isLocalProtocolAccessibleForAllDealers = aLocalProtocolAccessibleForAllDealers;
	}

	/**
	 * Is national protocol exported as local boolean.
	 *
	 * @return the nationalProtocolExportedAsLocal
	 */
	public boolean isNationalProtocolExportedAsLocal() {
		return isNationalProtocolExportedAsLocal;
	}

	/**
	 * Sets national protocol exported as local.
	 *
	 * @param aNationalProtocolExportedAsLocal the nationalProtocolExportedAsLocal
	 */
	public void setNationalProtocolExportedAsLocal(boolean aNationalProtocolExportedAsLocal) {
		isNationalProtocolExportedAsLocal = aNationalProtocolExportedAsLocal;
	}

	/**
	 * Gets maximal migrated protocol base condition valid until.
	 *
	 * @return the maximalMigratedProtocolBaseConditionValidUntil
	 */
	public Date getMaximalMigratedProtocolBaseConditionValidUntil() {
		return maximalMigratedProtocolBaseConditionValidUntil;
	}

	/**
	 * Sets maximal migrated protocol base condition valid until.
	 *
	 * @param aMaximalMigratedProtocolBaseConditionValidUntil the maximalMigratedProtocolBaseConditionValidUntil
	 */
	public void setMaximalMigratedProtocolBaseConditionValidUntil(Date aMaximalMigratedProtocolBaseConditionValidUntil) {
		maximalMigratedProtocolBaseConditionValidUntil = aMaximalMigratedProtocolBaseConditionValidUntil;
	}

	/**
	 * Gets profitability study progress duration in minutes.
	 *
	 * @return the profitabilityStudyProgressDurationInMinutes
	 */
	public Integer getProfitabilityStudyProgressDurationInMinutes() {
		return profitabilityStudyProgressDurationInMinutes;
	}

	/**
	 * Sets profitability study progress duration in minutes.
	 *
	 * @param aProfitabilityStudyProgressDurationInMinutes the profitabilityStudyProgressDurationInMinutes
	 */
	public void setProfitabilityStudyProgressDurationInMinutes(Integer aProfitabilityStudyProgressDurationInMinutes) {
		profitabilityStudyProgressDurationInMinutes = aProfitabilityStudyProgressDurationInMinutes;
	}

	/**
	 * Is bonus on production year boolean.
	 *
	 * @return the bonusOnProductionYear
	 */
	public boolean isBonusOnProductionYear() {
		return isBonusOnProductionYear;
	}

	/**
	 * Sets bonus on production year.
	 *
	 * @param aBonusOnProductionYear the bonusOnProductionYear
	 */
	public void setBonusOnProductionYear(boolean aBonusOnProductionYear) {
		isBonusOnProductionYear = aBonusOnProductionYear;
	}

	/**
	 * Gets financial approval opinion authorization expiration in hours.
	 *
	 * @return the financialApprovalOpinionAuthorizationExpirationInHours
	 */
	public Integer getFinancialApprovalOpinionAuthorizationExpirationInHours() {
		return financialApprovalOpinionAuthorizationExpirationInHours;
	}

	/**
	 * Sets financial approval opinion authorization expiration in hours.
	 *
	 * @param aFinancialApprovalOpinionAuthorizationExpirationInHours the financialApprovalOpinionAuthorizationExpirationInHours
	 */
	public void setFinancialApprovalOpinionAuthorizationExpirationInHours(Integer aFinancialApprovalOpinionAuthorizationExpirationInHours) {
		financialApprovalOpinionAuthorizationExpirationInHours = aFinancialApprovalOpinionAuthorizationExpirationInHours;
	}

	/**
	 * Is protocol management supported boolean.
	 *
	 * @return the protocolManagementSupported
	 */
	public boolean isProtocolManagementSupported() {
		return isProtocolManagementSupported;
	}

	/**
	 * Sets protocol management supported.
	 *
	 * @param aProtocolManagementSupported the protocolManagementSupported
	 */
	public void setProtocolManagementSupported(boolean aProtocolManagementSupported) {
		isProtocolManagementSupported = aProtocolManagementSupported;
	}

	/**
	 * Is financial approval supported boolean.
	 *
	 * @return the financialApprovalSupported
	 */
	public boolean isFinancialApprovalSupported() {
		return isFinancialApprovalSupported;
	}

	/**
	 * Sets financial approval supported.
	 *
	 * @param aFinancialApprovalSupported the financialApprovalSupported
	 */
	public void setFinancialApprovalSupported(boolean aFinancialApprovalSupported) {
		isFinancialApprovalSupported = aFinancialApprovalSupported;
	}

	/**
	 * Is profitability study mandatory for financial approval boolean.
	 *
	 * @return the profitabilityStudyMandatoryForFinancialApproval
	 */
	public boolean isProfitabilityStudyMandatoryForFinancialApproval() {
		return isProfitabilityStudyMandatoryForFinancialApproval;
	}

	/**
	 * Sets profitability study mandatory for financial approval.
	 *
	 * @param aProfitabilityStudyMandatoryForFinancialApproval the profitabilityStudyMandatoryForFinancialApproval
	 */
	public void setProfitabilityStudyMandatoryForFinancialApproval(boolean aProfitabilityStudyMandatoryForFinancialApproval) {
		isProfitabilityStudyMandatoryForFinancialApproval = aProfitabilityStudyMandatoryForFinancialApproval;
	}

	/**
	 * Is discount amount supported boolean.
	 *
	 * @return the discountAmountSupported
	 */
	public boolean isDiscountAmountSupported() {
		return isDiscountAmountSupported;
	}

	/**
	 * Sets discount amount supported.
	 *
	 * @param aDiscountAmountSupported the discountAmountSupported
	 */
	public void setDiscountAmountSupported(boolean aDiscountAmountSupported) {
		isDiscountAmountSupported = aDiscountAmountSupported;
	}

	/**
	 * Is regular init export supported boolean.
	 *
	 * @return the regularInitExportSupported
	 */
	public boolean isRegularInitExportSupported() {
		return isRegularInitExportSupported;
	}

	/**
	 * Sets regular init export supported.
	 *
	 * @param aRegularInitExportSupported the regularInitExportSupported
	 */
	public void setRegularInitExportSupported(boolean aRegularInitExportSupported) {
		isRegularInitExportSupported = aRegularInitExportSupported;
	}

	/**
	 * Is passenger car supported boolean.
	 *
	 * @return the passengerCarSupported
	 */
	public boolean isPassengerCarSupported() {
		return isPassengerCarSupported;
	}

	/**
	 * Sets passenger car supported.
	 *
	 * @param aPassengerCarSupported the passengerCarSupported
	 */
	public void setPassengerCarSupported(boolean aPassengerCarSupported) {
		isPassengerCarSupported = aPassengerCarSupported;
	}

	/**
	 * Is commercial car supported boolean.
	 *
	 * @return the commercialCarSupported
	 */
	public boolean isCommercialCarSupported() {
		return isCommercialCarSupported;
	}

	/**
	 * Sets commercial car supported.
	 *
	 * @param aCommercialCarSupported the commercialCarSupported
	 */
	public void setCommercialCarSupported(boolean aCommercialCarSupported) {
		isCommercialCarSupported = aCommercialCarSupported;
	}

	/**
	 * Gets ft export terminated protocols threshold in months.
	 *
	 * @return the ftExportTerminatedProtocolsThresholdInMonths
	 */
	public Integer getFtExportTerminatedProtocolsThresholdInMonths() {
		return ftExportTerminatedProtocolsThresholdInMonths;
	}

	/**
	 * Sets ft export terminated protocols threshold in months.
	 *
	 * @param aFtExportTerminatedProtocolsThresholdInMonths the ftExportTerminatedProtocolsThresholdInMonths
	 */
	public void setFtExportTerminatedProtocolsThresholdInMonths(Integer aFtExportTerminatedProtocolsThresholdInMonths) {
		ftExportTerminatedProtocolsThresholdInMonths = aFtExportTerminatedProtocolsThresholdInMonths;
	}

	/**
	 * Is scoring tool supported boolean.
	 *
	 * @return the boolean
	 */
	public boolean isScoringToolSupported() {
		return isScoringToolSupported;
	}

	/**
	 * Sets scoring tool supported.
	 *
	 * @param aScoringToolSupported the scoring tool supported
	 */
	public void setScoringToolSupported(boolean aScoringToolSupported) {
		isScoringToolSupported = aScoringToolSupported;
	}

	/**
	 * Is scoring tool supported for all dealers boolean.
	 *
	 * @return the boolean
	 */
	public boolean isScoringToolSupportedForAllDealers() {
		return isScoringToolSupportedForAllDealers;
	}

	/**
	 * Sets scoring tool supported for all dealers.
	 *
	 * @param aScoringToolSupportedForAllDealers the scoring tool supported for all dealers
	 */
	public void setScoringToolSupportedForAllDealers(boolean aScoringToolSupportedForAllDealers) {
		isScoringToolSupportedForAllDealers = aScoringToolSupportedForAllDealers;
	}

	/**
	 * @return the maxAutomaticSolicitationCarPoolsRatioThreshold
	 */
	public BigDecimal getMaxAutomaticSolicitationCarPoolsRatioThreshold() {
		return maxAutomaticSolicitationCarPoolsRatioThreshold;
	}

	/**
	 * @param aMaxAutomaticSolicitationCarPoolsRatioThreshold the maxAutomaticSolicitationCarPoolsRatioThreshold
	 */
	public void setMaxAutomaticSolicitationCarPoolsRatioThreshold(BigDecimal aMaxAutomaticSolicitationCarPoolsRatioThreshold) {
		maxAutomaticSolicitationCarPoolsRatioThreshold = aMaxAutomaticSolicitationCarPoolsRatioThreshold;
	}

	/**
	 * @return the maxAutomaticSolicitationCarPoolCarCountRatioThreshold
	 */
	public BigDecimal getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold() {
		return maxAutomaticSolicitationCarPoolCarCountRatioThreshold;
	}

	/**
	 * @param aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold the maxAutomaticSolicitationCarPoolCarCountRatioThreshold
	 */
	public void setMaxAutomaticSolicitationCarPoolCarCountRatioThreshold(BigDecimal aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold) {
		maxAutomaticSolicitationCarPoolCarCountRatioThreshold = aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold;
	}

	/**
	 * @return the minAutomaticSolicitationCarCountThreshold
	 */
	public Integer getMinAutomaticSolicitationCarCountThreshold() {
		return minAutomaticSolicitationCarCountThreshold;
	}

	/**
	 * @param aMinAutomaticSolicitationCarCountThreshold the minAutomaticSolicitationCarCountThreshold
	 */
	public void setMinAutomaticSolicitationCarCountThreshold(Integer aMinAutomaticSolicitationCarCountThreshold) {
		minAutomaticSolicitationCarCountThreshold = aMinAutomaticSolicitationCarCountThreshold;
	}

	/**
	 * @return the centralAccountSystemConfigurationCollection
	 */
	public Collection<BCcCentralAccountSystemConfigurationEO> getCentralAccountSystemConfigurationCollection() {
		return centralAccountSystemConfigurationCollection;
	}

}
