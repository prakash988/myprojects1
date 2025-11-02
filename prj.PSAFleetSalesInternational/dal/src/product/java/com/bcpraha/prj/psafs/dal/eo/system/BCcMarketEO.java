package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoMarket;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDistanceUnitTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcMarketEO}</p>
 * <p>Description: Market EO</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 16.7.2020 14:54:58
 */
@Entity
@Table(name = BCcgMetadata.LSY_MARKET_ENTITY.ENTITY_NAME)
public class BCcMarketEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiPsaSsoMarket {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.MARKET_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_CODE_NULLABLE, length = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_CODE_LENGTH, insertable = false, updatable = false)
	private String marketCode;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.MARKET_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_NAME_NULLABLE, length = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_NAME_LENGTH, insertable = false, updatable = false)
	private String marketName;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.NSC_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_MARKET_ENTITY.NSC_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.NSC_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.NSC_NAME_NULLABLE, length = BCcgMetadata.LSY_MARKET_ENTITY.NSC_NAME_LENGTH, insertable = false, updatable = false)
	private String nscName;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_INTERNATIONAL_MARKET_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_INTERNATIONAL_MARKET_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_INTERNATIONAL_MARKET_NULLABLE, insertable = false, updatable = false)
	private boolean isInternationalMarket;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_MARKET_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_MARKET_ENTITY.PREFERRED_LANGUAGE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	private BCcLanguageEO preferredLanguage;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.CURRENCY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_MARKET_ENTITY.CURRENCY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_MARKET_ENTITY.CURRENCY_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.CURRENCY_ID_NULLABLE, insertable = false, updatable = false)
	private BCcCurrencyEO currency;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.TIME_ZONE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_MARKET_ENTITY.TIME_ZONE_LENGTH)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.TIME_ZONE_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.TIME_ZONE_NULLABLE, length = BCcgMetadata.LSY_MARKET_ENTITY.TIME_ZONE_LENGTH, insertable = false, updatable = false)
	private String timeZone;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.DISTANCE_UNIT_TYPE_NULLABLE)
	@Type(type = BCcDistanceUnitTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.DISTANCE_UNIT_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.DISTANCE_UNIT_TYPE_NULLABLE, length = BCcgMetadata.LSY_MARKET_ENTITY.DISTANCE_UNIT_TYPE_LENGTH)
	private BCnDistanceUnitType distanceUnitType;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_DS_RRDI_SHARED_WITH_CITROEN_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_DS_RRDI_SHARED_WITH_CITROEN_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_DS_RRDI_SHARED_WITH_CITROEN_NULLABLE, insertable = false, updatable = false)
	private boolean isDsRrdiSharedWithCitroen;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_TYPE_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_TYPE_NULLABLE, length = BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_TYPE_LENGTH, insertable = false, updatable = false)
	private String customerNationalIdentType;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_NAME_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_NAME_NULLABLE, length = BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_NAME_LENGTH)
	private String customerNationalIdentName;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.PROTOCOL_REMAINING_DAYS_THRESHOLD_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.PROTOCOL_REMAINING_DAYS_THRESHOLD_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.PROTOCOL_REMAINING_DAYS_THRESHOLD_NULLABLE)
	private Integer protocolRemainingDaysThreshold;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_WITHOUT_PROTOCOL_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_WITHOUT_PROTOCOL_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.CUSTOMER_WITHOUT_PROTOCOL_IN_DAYS_NULLABLE)
	private Integer customerWithoutProtocolInDays;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.DEFAULT_DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.DEFAULT_DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.DEFAULT_DISCOUNT_TYPE_NULLABLE, length = BCcgMetadata.LSY_MARKET_ENTITY.DEFAULT_DISCOUNT_TYPE_LENGTH)
	private BCnDiscountType defaultDiscountType;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.SHORT_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.SHORT_TERM_SOLICITATION_ANALYSIS_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.SHORT_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE)
	private Integer shortTermSolicitationAnalysisInDays;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.LONG_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.LONG_TERM_SOLICITATION_ANALYSIS_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.LONG_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE)
	private Integer longTermSolicitationAnalysisInDays;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.SCORING_POINTS_VALIDITY_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.SCORING_POINTS_VALIDITY_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.SCORING_POINTS_VALIDITY_IN_DAYS_NULLABLE)
	private Integer scoringPointsValidityInDays;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_SCORING_TOOL_PROTOCOL_SOLICITATION_DOCUMENT_MANDATORY_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_SCORING_TOOL_PROTOCOL_SOLICITATION_DOCUMENT_MANDATORY_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_SCORING_TOOL_PROTOCOL_SOLICITATION_DOCUMENT_MANDATORY_NULLABLE)
	private boolean isScoringToolProtocolSolicitationDocumentMandatory;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_C1ST_CUSTOMER_MANAGEMENT_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_C1ST_CUSTOMER_MANAGEMENT_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_C1ST_CUSTOMER_MANAGEMENT_SUPPORTED_NULLABLE, insertable = false, updatable = false)
	private boolean isC1stCustomerManagementSupported;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_PROTOCOL_MANAGEMENT_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_PROTOCOL_MANAGEMENT_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_PROTOCOL_MANAGEMENT_SUPPORTED_NULLABLE)
	private boolean isProtocolManagementSupported;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_MULTI_MANDANT_PROTOCOL_CREATION_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_MULTI_MANDANT_PROTOCOL_CREATION_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_MULTI_MANDANT_PROTOCOL_CREATION_SUPPORTED_NULLABLE)
	private boolean isMultiMandantProtocolCreationSupported;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_DEFAULT_DISCOUNT_GENERATED_IN_PROTOCOL_SOLICITATION_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_DEFAULT_DISCOUNT_GENERATED_IN_PROTOCOL_SOLICITATION_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_DEFAULT_DISCOUNT_GENERATED_IN_PROTOCOL_SOLICITATION_NULLABLE)
	private boolean isDefaultDiscountGeneratedInProtocolSolicitation;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_FINANCIAL_APPROVAL_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_FINANCIAL_APPROVAL_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_FINANCIAL_APPROVAL_SUPPORTED_NULLABLE)
	private boolean isFinancialApprovalSupported;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_ALPHANUMERIC_ZIP_CODE_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_ALPHANUMERIC_ZIP_CODE_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_ALPHANUMERIC_ZIP_CODE_SUPPORTED_NULLABLE)
	private boolean isAlphanumericZipCodeSupported;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_DVLA_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_DVLA_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_DVLA_SUPPORTED_NULLABLE)
	private boolean isDvlaSupported;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_CAP_REFERENCE_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_CAP_REFERENCE_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_CAP_REFERENCE_SUPPORTED_NULLABLE)
	private boolean isCapReferenceSupported;

	@Nullable(BCcgMetadata.LSY_MARKET_ENTITY.IS_LOGIN_ENABLED_NULLABLE)
	@Column(name = BCcgMetadata.LSY_MARKET_ENTITY.IS_LOGIN_ENABLED_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_ENTITY.IS_LOGIN_ENABLED_NULLABLE)
	private boolean isLoginEnabled;

	@OneToMany(mappedBy = BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcMarketMandantEO> marketMandantCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.MARKET_COUNTRY_EO.MARKET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcMarketCountryEO> marketCountryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcMarketEO}
	 */
	public BCcMarketEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getMarketId();
	}

	/**
	 * Gets market id.
	 *
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getItemId() {
		return getMarketId();
	}

	/**
	 * Gets market code.
	 *
	 * @return the marketCode
	 */
	public String getMarketCode() {
		return marketCode;
	}

	@Override
	public String getItemCode() {
		return getMarketCode();
	}

	@Override
	public String getSsoMarketCode() {
		return getMarketCode();
	}

	/**
	 * Gets market name.
	 *
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	@Override
	public String getItemName() {
		return getMarketName();
	}

	/**
	 * Gets nsc name.
	 *
	 * @return the nscName
	 */
	public String getNscName() {
		return nscName;
	}

	/**
	 * Is international market boolean.
	 *
	 * @return the internationalMarket
	 */
	public boolean isInternationalMarket() {
		return isInternationalMarket;
	}

	/**
	 * Gets preferred language.
	 *
	 * @return the preferredLanguage
	 */
	public BCcLanguageEO getPreferredLanguage() {
		return preferredLanguage;
	}

	/**
	 * Sets preferred language.
	 *
	 * @param aPreferredLanguage the preferred language
	 */
	public void setPreferredLanguage(BCcLanguageEO aPreferredLanguage) {
		preferredLanguage = aPreferredLanguage;
	}

	/**
	 * Gets currency.
	 *
	 * @return the currency
	 */
	public BCcCurrencyEO getCurrency() {
		return currency;
	}

	/**
	 * Gets time zone.
	 *
	 * @return the timeZone
	 */
	public String getTimeZone() {
		return timeZone;
	}

	/**
	 * Gets distance unit type.
	 *
	 * @return the distanceUnitType
	 */
	public BCnDistanceUnitType getDistanceUnitType() {
		return distanceUnitType;
	}

	/**
	 * Sets distance unit type.
	 *
	 * @param aDistanceUnitType the distance unit type
	 */
	public void setDistanceUnitType(BCnDistanceUnitType aDistanceUnitType) {
		distanceUnitType = aDistanceUnitType;
	}

	/**
	 * Is ds rrdi shared with citroen boolean.
	 *
	 * @return the dsRrdiSharedWithCitroen
	 */
	public boolean isDsRrdiSharedWithCitroen() {
		return isDsRrdiSharedWithCitroen;
	}

	/**
	 * Gets customer national ident type.
	 *
	 * @return the customerNationalIdentType
	 */
	public String getCustomerNationalIdentType() {
		return customerNationalIdentType;
	}

	/**
	 * Gets customer national ident name.
	 *
	 * @return the customerNationalIdentName
	 */
	public String getCustomerNationalIdentName() {
		return customerNationalIdentName;
	}

	/**
	 * Sets customer national ident name.
	 *
	 * @param aCustomerNationalIdentName the customer national ident name
	 */
	public void setCustomerNationalIdentName(String aCustomerNationalIdentName) {
		customerNationalIdentName = aCustomerNationalIdentName;
	}

	/**
	 * Gets protocol remaining days threshold.
	 *
	 * @return the protocolRemainingDaysThreshold
	 */
	public Integer getProtocolRemainingDaysThreshold() {
		return protocolRemainingDaysThreshold;
	}

	/**
	 * Sets protocol remaining days threshold.
	 *
	 * @param aProtocolRemainingDaysThreshold the protocol remaining days threshold
	 */
	public void setProtocolRemainingDaysThreshold(Integer aProtocolRemainingDaysThreshold) {
		protocolRemainingDaysThreshold = aProtocolRemainingDaysThreshold;
	}

	/**
	 * Gets customer without protocol in days.
	 *
	 * @return the customerWithoutProtocolInDays
	 */
	public Integer getCustomerWithoutProtocolInDays() {
		return customerWithoutProtocolInDays;
	}

	/**
	 * Sets customer without protocol in days.
	 *
	 * @param aCustomerWithoutProtocolInDays the customer without protocol in days
	 */
	public void setCustomerWithoutProtocolInDays(Integer aCustomerWithoutProtocolInDays) {
		customerWithoutProtocolInDays = aCustomerWithoutProtocolInDays;
	}

	/**
	 * Gets default discount type.
	 *
	 * @return the defaultDiscountType
	 */
	public BCnDiscountType getDefaultDiscountType() {
		return defaultDiscountType;
	}

	/**
	 * @return the shortTermSolicitationAnalysisInDays
	 */
	public Integer getShortTermSolicitationAnalysisInDays() {
		return shortTermSolicitationAnalysisInDays;
	}

	/**
	 * @param aShortTermSolicitationAnalysisInDays the shortTermSolicitationAnalysisInDays
	 */
	public void setShortTermSolicitationAnalysisInDays(Integer aShortTermSolicitationAnalysisInDays) {
		shortTermSolicitationAnalysisInDays = aShortTermSolicitationAnalysisInDays;
	}

	/**
	 * @return the longTermSolicitationAnalysisInDays
	 */
	public Integer getLongTermSolicitationAnalysisInDays() {
		return longTermSolicitationAnalysisInDays;
	}

	/**
	 * @param aLongTermSolicitationAnalysisInDays the longTermSolicitationAnalysisInDays
	 */
	public void setLongTermSolicitationAnalysisInDays(Integer aLongTermSolicitationAnalysisInDays) {
		longTermSolicitationAnalysisInDays = aLongTermSolicitationAnalysisInDays;
	}

	/**
	 * @return the scoringPointsValidityInDays
	 */
	public Integer getScoringPointsValidityInDays() {
		return scoringPointsValidityInDays;
	}

	/**
	 * @param aScoringPointsValidityInDays the scoringPointsValidityInDays
	 */
	public void setScoringPointsValidityInDays(Integer aScoringPointsValidityInDays) {
		scoringPointsValidityInDays = aScoringPointsValidityInDays;
	}

	/**
	 * Is scoring tool protocol solicitation document mandatory boolean.
	 *
	 * @return the scoringToolProtocolSolicitationDocumentMandatory
	 */
	public boolean isScoringToolProtocolSolicitationDocumentMandatory() {
		return isScoringToolProtocolSolicitationDocumentMandatory;
	}

	/**
	 * @param aScoringToolProtocolSolicitationDocumentMandatory the scoringToolProtocolSolicitationDocumentMandatory
	 */
	public void setScoringToolProtocolSolicitationDocumentMandatory(boolean aScoringToolProtocolSolicitationDocumentMandatory) {
		isScoringToolProtocolSolicitationDocumentMandatory = aScoringToolProtocolSolicitationDocumentMandatory;
	}

	/**
	 * Is c1st customer management supported boolean.
	 *
	 * @return the c1stCustomerManagementSupported
	 */
	public boolean isC1stCustomerManagementSupported() {
		return isC1stCustomerManagementSupported;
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
	 * @param aProtocolManagementSupported the protocol management supported
	 */
	public void setProtocolManagementSupported(boolean aProtocolManagementSupported) {
		isProtocolManagementSupported = aProtocolManagementSupported;
	}

	/**
	 * @return the multiMandantProtocolCreationSupported
	 */
	public boolean isMultiMandantProtocolCreationSupported() {
		return isMultiMandantProtocolCreationSupported;
	}

	/**
	 * @param aMultiMandantProtocolCreationSupported the multiMandantProtocolCreationSupported
	 */
	public void setMultiMandantProtocolCreationSupported(boolean aMultiMandantProtocolCreationSupported) {
		isMultiMandantProtocolCreationSupported = aMultiMandantProtocolCreationSupported;
	}

	/**
	 * Is default discount generated in protocol solicitation boolean.
	 *
	 * @return the defaultDiscountGeneratedInProtocolSolicitation
	 */
	public boolean isDefaultDiscountGeneratedInProtocolSolicitation() {
		return isDefaultDiscountGeneratedInProtocolSolicitation;
	}

	/**
	 * @param aDefaultDiscountGeneratedInProtocolSolicitation the defaultDiscountGeneratedInProtocolSolicitation
	 */
	public void setDefaultDiscountGeneratedInProtocolSolicitation(boolean aDefaultDiscountGeneratedInProtocolSolicitation) {
		isDefaultDiscountGeneratedInProtocolSolicitation = aDefaultDiscountGeneratedInProtocolSolicitation;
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
	 * Is alphanumeric zip code supported boolean.
	 *
	 * @return thelphanumericZipCodeSupported
	 */
	public boolean isAlphanumericZipCodeSupported() {
		return isAlphanumericZipCodeSupported;
	}

	/**
	 * Sets alphanumeric zip code supported.
	 *
	 * @param aAlphanumericZipCodeSupported the alphanumeric zip code supported
	 */
	public void setAlphanumericZipCodeSupported(boolean aAlphanumericZipCodeSupported) {
		isAlphanumericZipCodeSupported = aAlphanumericZipCodeSupported;
	}

	/**
	 * Is dvla supported boolean.
	 *
	 * @return the dvlaSupported
	 */
	public boolean isDvlaSupported() {
		return isDvlaSupported;
	}

	/**
	 * Sets dvla supported.
	 *
	 * @param aDvlaSupported the dvla supported
	 */
	public void setDvlaSupported(boolean aDvlaSupported) {
		isDvlaSupported = aDvlaSupported;
	}

	/**
	 * Is cap reference supported boolean.
	 *
	 * @return the capReferenceSupported
	 */
	public boolean isCapReferenceSupported() {
		return isCapReferenceSupported;
	}

	/**
	 * Sets cap reference supported.
	 *
	 * @param aCapReferenceSupported the cap reference supported
	 */
	public void setCapReferenceSupported(boolean aCapReferenceSupported) {
		isCapReferenceSupported = aCapReferenceSupported;
	}

	/**
	 * Is login enabled boolean.
	 *
	 * @return the loginEnabled
	 */
	public boolean isLoginEnabled() {
		return isLoginEnabled;
	}

	/**
	 * Sets login enabled.
	 *
	 * @param aLoginEnabled the loginEnabled
	 */
	public void setLoginEnabled(boolean aLoginEnabled) {
		isLoginEnabled = aLoginEnabled;
	}

	/**
	 * Gets market mandant collection.
	 *
	 * @return the marketMandantCollection
	 */
	public Collection<BCcMarketMandantEO> getMarketMandantCollection() {
		return marketMandantCollection;
	}

	/**
	 * Gets market country collection.
	 *
	 * @return the marketCountryCollection
	 */
	public Collection<BCcMarketCountryEO> getMarketCountryCollection() {
		return marketCountryCollection;
	}
}
