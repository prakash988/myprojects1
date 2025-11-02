package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProfitabilityStudyStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProfitabilityStudyTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyEO}
 * </p>
 * <p>
 * Description: profitability study EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7 /14/2021 12:40 AM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.SEQUENCE_NAME)
})
public class BCcProfitabilityStudyEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_ID_NULLABLE, unique = true)
	private BCcDataId profitabilityStudyId;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_CODE_NULLABLE, length = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_CODE_LENGTH)
	private String profitabilityStudyCode;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_TYPE_NULLABLE)
	@Type(type = BCcProfitabilityStudyTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_TYPE_NULLABLE)
	private BCnProfitabilityStudyType profitabilityStudyType;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.STATE_NULLABLE)
	@Type(type = BCcProfitabilityStudyStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.STATE_NULLABLE, length = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.STATE_LENGTH)
	private BCnProfitabilityStudyState state;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.EXPIRED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.EXPIRED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.EXPIRED_AT_NULLABLE)
	private Date expiredAt;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_HISTORICAL_PROTOCOL_PROFITABILITY_STUDY_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_HISTORICAL_PROTOCOL_PROFITABILITY_STUDY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_HISTORICAL_PROTOCOL_PROFITABILITY_STUDY_NULLABLE)
	private boolean isHistoricalProtocolProfitabilityStudy;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ANNUAL_POTENTIAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ANNUAL_POTENTIAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ANNUAL_POTENTIAL_CAR_COUNT_NULLABLE)
	private Integer annualPotentialCarCount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PERCENTAGE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PERCENTAGE_NULLABLE)
	private BigDecimal estimatedRbcvPercentage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.ESTIMATED_RBCV_PER_CAR_AMOUNT_NULLABLE)
	private BigDecimal estimatedRbcvPerCarAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.TARGETED_RBCV_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.TARGETED_RBCV_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.TARGETED_RBCV_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.TARGETED_RBCV_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.TARGETED_RBCV_AMOUNT_NULLABLE)
	private BigDecimal targetedRbcvAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.FINANCING_TYPE_NULLABLE)
	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.FINANCING_TYPE_NULLABLE)
	private BCnProtocolFinancingType financingType;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.EXCHANGE_RATE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.EXCHANGE_RATE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.EXCHANGE_RATE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.EXCHANGE_RATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.EXCHANGE_RATE_NULLABLE)
	private BigDecimal exchangeRate;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CURRENCY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CURRENCY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CURRENCY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CURRENCY_ID_NULLABLE)
	private BCcCurrencyEO currency;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_PERCENTAGE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_PERCENTAGE_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_PERCENTAGE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_PERCENTAGE_NULLABLE)
	private BigDecimal buybackProvisionPercentage;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.BUYBACK_PROVISION_AMOUNT_NULLABLE)
	private BigDecimal buybackProvisionAmount;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_VOLUME_BONUS_CONSIDERED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_VOLUME_BONUS_CONSIDERED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_VOLUME_BONUS_CONSIDERED_NULLABLE)
	private boolean isVolumeBonusConsidered;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_SPECIAL_BONUS_CONSIDERED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_SPECIAL_BONUS_CONSIDERED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_SPECIAL_BONUS_CONSIDERED_NULLABLE)
	private boolean isSpecialBonusConsidered;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_RANGE_BONUS_CONSIDERED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_RANGE_BONUS_CONSIDERED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.IS_RANGE_BONUS_CONSIDERED_NULLABLE)
	private boolean isRangeBonusConsidered;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.DEAL_SHEET_DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.DEAL_SHEET_DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.DEAL_SHEET_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.DEAL_SHEET_DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO dealSheetDocument;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROFITABILITY_STUDY_CAR_MODEL_EO.PROFITABILITY_STUDY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProfitabilityStudyCarModelEO> profitabilityStudyCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROFITABILITY_STUDY_MESSAGE_EO.PROFITABILITY_STUDY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProfitabilityStudyMessageEO> profitabilityStudyMessageCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_EO.PROFITABILITY_STUDY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalEO> financialApprovalCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProfitabilityStudyEO}
	 */
	public BCcProfitabilityStudyEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProfitabilityStudyId();
	}

	/**
	 * @return profitability study id
	 */
	public BCcDataId getProfitabilityStudyId() {
		return profitabilityStudyId;
	}

	/**
	 * @return protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return protocol request
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * @param aProtocolRequest protocol request
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
	}

	/**
	 * @return profitability study code
	 */
	public String getProfitabilityStudyCode() {
		return profitabilityStudyCode;
	}

	/**
	 * @param aProfitabilityStudyCode profitability study code
	 */
	public void setProfitabilityStudyCode(String aProfitabilityStudyCode) {
		profitabilityStudyCode = aProfitabilityStudyCode;
	}

	/**
	 * @return profitability study type
	 */
	public BCnProfitabilityStudyType getProfitabilityStudyType() {
		return profitabilityStudyType;
	}

	/**
	 * @param aProfitabilityStudyType profitability study type
	 */
	public void setProfitabilityStudyType(BCnProfitabilityStudyType aProfitabilityStudyType) {
		profitabilityStudyType = aProfitabilityStudyType;
	}

	/**
	 * @return state
	 */
	public BCnProfitabilityStudyState getState() {
		return state;
	}

	/**
	 * @param aState state
	 */
	public void setState(BCnProfitabilityStudyState aState) {
		state = aState;
	}

	/**
	 * @return the expiredAt
	 */
	public Date getExpiredAt() {
		return expiredAt;
	}

	/**
	 * @param aExpiredAt the expiredAt
	 */
	public void setExpiredAt(Date aExpiredAt) {
		expiredAt = aExpiredAt;
	}

	/**
	 * @return is historical protocol profitability study
	 */
	public boolean isHistoricalProtocolProfitabilityStudy() {
		return isHistoricalProtocolProfitabilityStudy;
	}

	/**
	 * @param aHistoricalProtocolProfitabilityStudy is historical protocol profitability study
	 */
	public void setHistoricalProtocolProfitabilityStudy(boolean aHistoricalProtocolProfitabilityStudy) {
		isHistoricalProtocolProfitabilityStudy = aHistoricalProtocolProfitabilityStudy;
	}

	/**
	 * @return valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return annual potential car count
	 */
	public Integer getAnnualPotentialCarCount() {
		return annualPotentialCarCount;
	}

	/**
	 * @param aAnnualPotentialCarCount annual potential car count
	 */
	public void setAnnualPotentialCarCount(Integer aAnnualPotentialCarCount) {
		annualPotentialCarCount = aAnnualPotentialCarCount;
	}

	/**
	 * @return estimated rbcv percentage
	 */
	public BigDecimal getEstimatedRbcvPercentage() {
		return estimatedRbcvPercentage;
	}

	/**
	 * @param aEstimatedRbcvPercentage estimated rbcv percentage
	 */
	public void setEstimatedRbcvPercentage(BigDecimal aEstimatedRbcvPercentage) {
		estimatedRbcvPercentage = aEstimatedRbcvPercentage;
	}

	/**
	 * @return estimated rbcv per car amount
	 */
	public BigDecimal getEstimatedRbcvPerCarAmount() {
		return estimatedRbcvPerCarAmount;
	}

	/**
	 * @param aEstimatedRbcvPerCarAmount estimated rbcv per car amount
	 */
	public void setEstimatedRbcvPerCarAmount(BigDecimal aEstimatedRbcvPerCarAmount) {
		estimatedRbcvPerCarAmount = aEstimatedRbcvPerCarAmount;
	}

	/**
	 * @return targeted rbcv amount
	 */
	public BigDecimal getTargetedRbcvAmount() {
		return targetedRbcvAmount;
	}

	/**
	 * @param aTargetedRbcvAmount targeted rbcv amount
	 */
	public void setTargetedRbcvAmount(BigDecimal aTargetedRbcvAmount) {
		targetedRbcvAmount = aTargetedRbcvAmount;
	}

	/**
	 * @return the financingType
	 */
	public BCnProtocolFinancingType getFinancingType() {
		return financingType;
	}

	/**
	 * @param aFinancingType the financingType
	 */
	public void setFinancingType(BCnProtocolFinancingType aFinancingType) {
		financingType = aFinancingType;
	}

	/**
	 * @return exchange rate
	 */
	public BigDecimal getExchangeRate() {
		return exchangeRate;
	}

	/**
	 * @param aExchangeRate exchange rate
	 */
	public void setExchangeRate(BigDecimal aExchangeRate) {
		exchangeRate = aExchangeRate;
	}

	/**
	 * @return currency
	 */
	public BCcCurrencyEO getCurrency() {
		return currency;
	}

	/**
	 * @param aCurrency currency
	 */
	public void setCurrency(BCcCurrencyEO aCurrency) {
		currency = aCurrency;
	}

	/**
	 * @return the buyback provision percentage
	 */
	public BigDecimal getBuybackProvisionPercentage() {
		return buybackProvisionPercentage;
	}

	/**
	 * @param aBuybackProvisionPercentage the buyback provision percentage
	 */
	public void setBuybackProvisionPercentage(BigDecimal aBuybackProvisionPercentage) {
		buybackProvisionPercentage = aBuybackProvisionPercentage;
	}

	/**
	 * @return the buyback provision amount
	 */
	public BigDecimal getBuybackProvisionAmount() {
		return buybackProvisionAmount;
	}

	/**
	 * @param aBuybackProvisionAmount the buyback provision amount
	 */
	public void setBuybackProvisionAmount(BigDecimal aBuybackProvisionAmount) {
		buybackProvisionAmount = aBuybackProvisionAmount;
	}

	/**
	 * @return is volume bonus considered
	 */
	public boolean isVolumeBonusConsidered() {
		return isVolumeBonusConsidered;
	}

	/**
	 * @param aVolumeBonusConsidered is volume bonus considered
	 */
	public void setVolumeBonusConsidered(boolean aVolumeBonusConsidered) {
		isVolumeBonusConsidered = aVolumeBonusConsidered;
	}

	/**
	 * @return is special bonus considered
	 */
	public boolean isSpecialBonusConsidered() {
		return isSpecialBonusConsidered;
	}

	/**
	 * @param aSpecialBonusConsidered is special bonus considered
	 */
	public void setSpecialBonusConsidered(boolean aSpecialBonusConsidered) {
		isSpecialBonusConsidered = aSpecialBonusConsidered;
	}

	/**
	 * @return is range bonus considered
	 */
	public boolean isRangeBonusConsidered() {
		return isRangeBonusConsidered;
	}

	/**
	 * @param aRangeBonusConsidered is range bonus considered
	 */
	public void setRangeBonusConsidered(boolean aRangeBonusConsidered) {
		isRangeBonusConsidered = aRangeBonusConsidered;
	}

	/**
	 * @return the dealSheetDocument
	 */
	public BCcDocumentEO getDealSheetDocument() {
		return dealSheetDocument;
	}

	/**
	 * @param aDealSheetDocument the dealSheetDocument
	 */
	public void setDealSheetDocument(BCcDocumentEO aDealSheetDocument) {
		dealSheetDocument = aDealSheetDocument;
	}

	/**
	 * @return created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return profitability study car model collection
	 */
	public Collection<BCcProfitabilityStudyCarModelEO> getProfitabilityStudyCarModelCollection() {
		return profitabilityStudyCarModelCollection;
	}

	/**
	 * @return the profitabilityStudyMessageCollection
	 */
	public Collection<BCcProfitabilityStudyMessageEO> getProfitabilityStudyMessageCollection() {
		return profitabilityStudyMessageCollection;
	}

	/**
	 * @return financial approval collection
	 */
	public Collection<BCcFinancialApprovalEO> getFinancialApprovalCollection() {
		return financialApprovalCollection;
	}
}
