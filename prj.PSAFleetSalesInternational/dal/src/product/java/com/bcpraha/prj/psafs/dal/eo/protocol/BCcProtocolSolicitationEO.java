package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSolicitationCarPoolTypeUserEnumType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSolicitationTypeUserEnumType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationEO}
 * </p>
 * <p>
 * Description: Protocol solicitation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 12:06
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolSolicitationEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE, unique = true)
	private BCcDataId protocolSolicitationId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.DEALER_PERSON_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.DEALER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.DEALER_PERSON_ID_NULLABLE)
	private BCcDealerPersonEO dealerPerson;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_GENERATED_PROTOCOL_SOLICITATION_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_GENERATED_PROTOCOL_SOLICITATION_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_GENERATED_PROTOCOL_SOLICITATION_NULLABLE)
	boolean isGeneratedProtocolSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.ORIGINAL_PROTOCOL_SOLICITATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.ORIGINAL_PROTOCOL_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.ORIGINAL_PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.ORIGINAL_PROTOCOL_SOLICITATION_ID_NULLABLE)
	private BCcProtocolSolicitationEO originalProtocolSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_TYPE_NULLABLE)
	@Type(type = BCcProtocolSolicitationTypeUserEnumType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_TYPE_NULLABLE)
	private BCnProtocolSolicitationType protocolSolicitationType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_GROUP_ID_NULLABLE)
	private BCcScoringGroupEO scoringGroup;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.CAR_POOL_TYPE_NULLABLE)
	@Type(type = BCcProtocolSolicitationCarPoolTypeUserEnumType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.CAR_POOL_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.CAR_POOL_TYPE_NULLABLE)
	private BCnProtocolSolicitationCarPoolType carPoolType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.REFERENCE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.REFERENCE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.REFERENCE_DATE_NULLABLE)
	private Date referenceDate;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_MANUAL_SOLICITATION_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_MANUAL_SOLICITATION_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_MANUAL_SOLICITATION_NULLABLE)
	private boolean isManualSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_FORCED_MANUAL_SOLICITATION_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_FORCED_MANUAL_SOLICITATION_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_FORCED_MANUAL_SOLICITATION_NULLABLE)
	private boolean isForcedManualSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_REFERENCE_PROTOCOL_SOLICITATION_ID_NULLABLE)
	private BCcProtocolSolicitationEO scoringReferenceProtocolSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.EXTERNAL_CAR_POOL_TOTAL_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.EXTERNAL_CAR_POOL_TOTAL_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.EXTERNAL_CAR_POOL_TOTAL_COUNT_NULLABLE)
	private Integer externalCarPoolTotalCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_LEVEL_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_LEVEL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.SCORING_LEVEL_NULLABLE)
	private Integer scoringLevel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_STELLANTIS_FINANCING_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_STELLANTIS_FINANCING_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_STELLANTIS_FINANCING_NULLABLE)
	private boolean stellantisFinancing;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.FINANCING_TYPE_NULLABLE)
	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.FINANCING_TYPE_NULLABLE)
	private BCnProtocolFinancingType protocolFinancingType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_EXCLUDED_FROM_ANALYSIS_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_EXCLUDED_FROM_ANALYSIS_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ENTITY.IS_EXCLUDED_FROM_ANALYSIS_NULLABLE)
	private boolean isExcludedFromAnalysis;

	@OneToOne(mappedBy = BCcgEntityMetadata.PROTOCOL_SOLICITATION_TRANSACTION_EO.PROTOCOL_SOLICITATION)
	private BCcProtocolSolicitationTransactionEO protocolSolicitationTransaction;

	@OneToOne(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_SOLICITATION_EO.PROTOCOL_SOLICITATION)
	private BCcProtocolRequestSolicitationEO protocolRequestSolicitation;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_SOLICITATION_CAR_MODEL_EO.PROTOCOL_SOLICITATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolSolicitationCarModelEO> protocolSolicitationCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_SOLICITATION_CAR_POOL_EO.PROTOCOL_SOLICITATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolSolicitationCarPoolEO> protocolSolicitationCarPoolCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_SOLICITATION_DOCUMENT_EO.PROTOCOL_SOLICITATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolSolicitationDocumentEO> protocolSolicitationDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_SOLICITATION_SCORING_KPI_VALUE_EO.PROTOCOL_SOLICITATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolSolicitationScoringKpiValueEO> protocolSolicitationScoringKpiValueCollection = new ArrayList<>();

	/**
	 * {@link BCcProtocolSolicitationEO}
	 */
	public BCcProtocolSolicitationEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolSolicitationId();
	}

	/**
	 * Gets protocol solicitation id.
	 *
	 * @return the protocol solicitation id
	 */
	public BCcDataId getProtocolSolicitationId() {
		return protocolSolicitationId;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Gets dealer.
	 *
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * Sets dealer.
	 *
	 * @param aDealer the dealer
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * @return the dealerPerson
	 */
	public BCcDealerPersonEO getDealerPerson() {
		return dealerPerson;
	}

	/**
	 * @param aDealerPerson the dealerPerson
	 */
	public void setDealerPerson(BCcDealerPersonEO aDealerPerson) {
		dealerPerson = aDealerPerson;
	}

	/**
	 * Gets protocol solicitation type.
	 *
	 * @return the protocol solicitation type
	 */
	public BCnProtocolSolicitationType getProtocolSolicitationType() {
		return protocolSolicitationType;
	}

	/**
	 * @return the generatedProtocolSolicitation
	 */
	public boolean isGeneratedProtocolSolicitation() {
		return isGeneratedProtocolSolicitation;
	}

	/**
	 * @param aGeneratedProtocolSolicitation the generatedProtocolSolicitation
	 */
	public void setGeneratedProtocolSolicitation(boolean aGeneratedProtocolSolicitation) {
		isGeneratedProtocolSolicitation = aGeneratedProtocolSolicitation;
	}

	/**
	 * @return the originalProtocolSolicitation
	 */
	public BCcProtocolSolicitationEO getOriginalProtocolSolicitation() {
		return originalProtocolSolicitation;
	}

	/**
	 * @param aOriginalProtocolSolicitation the originalProtocolSolicitation
	 */
	public void setOriginalProtocolSolicitation(BCcProtocolSolicitationEO aOriginalProtocolSolicitation) {
		originalProtocolSolicitation = aOriginalProtocolSolicitation;
	}

	/**
	 * Sets protocol solicitation type.
	 *
	 * @param aProtocolSolicitationType the protocol solicitation type
	 */
	public void setProtocolSolicitationType(BCnProtocolSolicitationType aProtocolSolicitationType) {
		protocolSolicitationType = aProtocolSolicitationType;
	}

	/**
	 * Gets scoring group.
	 *
	 * @return the scoring group
	 */
	public BCcScoringGroupEO getScoringGroup() {
		return scoringGroup;
	}

	/**
	 * Sets scoring group.
	 *
	 * @param aScoringGroup the scoring group
	 */
	public void setScoringGroup(BCcScoringGroupEO aScoringGroup) {
		scoringGroup = aScoringGroup;
	}

	/**
	 * Gets promo code.
	 *
	 * @return the promo code
	 */
	public BCcPromoCodeEO getPromoCode() {
		return promoCode;
	}

	/**
	 * Sets promo code.
	 *
	 * @param aPromoCode the promo code
	 */
	public void setPromoCode(BCcPromoCodeEO aPromoCode) {
		promoCode = aPromoCode;
	}

	/**
	 * Gets protocol base condition.
	 *
	 * @return the protocol base condition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * Sets protocol base condition.
	 *
	 * @param aProtocolBaseCondition the protocol base condition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * Gets protocol.
	 *
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * Sets protocol.
	 *
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return the carPoolType
	 */
	public BCnProtocolSolicitationCarPoolType getCarPoolType() {
		return carPoolType;
	}

	/**
	 * @param aCarPoolType the carPoolType
	 */
	public void setCarPoolType(BCnProtocolSolicitationCarPoolType aCarPoolType) {
		carPoolType = aCarPoolType;
	}

	/**
	 * Gets reference date.
	 *
	 * @return reference date
	 */
	public Date getReferenceDate() {
		return referenceDate;
	}

	/**
	 * Sets reference date.
	 *
	 * @param aReferenceDate reference date
	 */
	public void setReferenceDate(Date aReferenceDate) {
		referenceDate = aReferenceDate;
	}

	/**
	 * @return the manualSolicitation
	 */
	public boolean isManualSolicitation() {
		return isManualSolicitation;
	}

	/**
	 * @param aManualSolicitation the manualSolicitation
	 */
	public void setManualSolicitation(boolean aManualSolicitation) {
		isManualSolicitation = aManualSolicitation;
	}

	/**
	 * @return the forcedManualSolicitation
	 */
	public boolean isForcedManualSolicitation() {
		return isForcedManualSolicitation;
	}

	/**
	 * @param aForcedManualSolicitation the forcedManualSolicitation
	 */
	public void setForcedManualSolicitation(boolean aForcedManualSolicitation) {
		isForcedManualSolicitation = aForcedManualSolicitation;
	}

	/**
	 * @return the scoringReferenceProtocolSolicitation
	 */
	public BCcProtocolSolicitationEO getScoringReferenceProtocolSolicitation() {
		return scoringReferenceProtocolSolicitation;
	}

	/**
	 * @param aScoringReferenceProtocolSolicitation the scoringReferenceProtocolSolicitation
	 */
	public void setScoringReferenceProtocolSolicitation(BCcProtocolSolicitationEO aScoringReferenceProtocolSolicitation) {
		scoringReferenceProtocolSolicitation = aScoringReferenceProtocolSolicitation;
	}

	/**
	 * @return the externalCarPoolTotalCount
	 */
	public Integer getExternalCarPoolTotalCount() {
		return externalCarPoolTotalCount;
	}

	/**
	 * @param aExternalCarPoolTotalCount the externalCarPoolTotalCount
	 */
	public void setExternalCarPoolTotalCount(Integer aExternalCarPoolTotalCount) {
		externalCarPoolTotalCount = aExternalCarPoolTotalCount;
	}

	/**
	 * @return the scoringLevel
	 */
	public Integer getScoringLevel() {
		return scoringLevel;
	}

	/**
	 * @param aScoringLevel the scoringLevel
	 */
	public void setScoringLevel(Integer aScoringLevel) {
		scoringLevel = aScoringLevel;
	}

//	/**
//	 * Is stellantis financing boolean.
//	 *
//	 * @return the boolean
//	 */
//	public boolean isStellantisFinancing() {
//		return stellantisFinancing;
//	}

	/**
	 * Sets stellantis financing.
	 *
	 * @param aStellantisFinancing the stellantis financing
	 */
	public void setStellantisFinancing(boolean aStellantisFinancing) {
		stellantisFinancing = aStellantisFinancing;
	}

//	/**
//	 * Gets protocol financing type.
//	 *
//	 * @return the protocol financing type
//	 */
//	public BCnProtocolFinancingType getProtocolFinancingType() {
//		return protocolFinancingType;
//	}

	/**
	 * Sets protocol financing type.
	 *
	 * @param aProtocolFinancingType the protocol financing type
	 */
	public void setProtocolFinancingType(BCnProtocolFinancingType aProtocolFinancingType) {
		protocolFinancingType = aProtocolFinancingType;
	}

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * Sets comment.
	 *
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	/**
	 * @return the excludedFromAnalysis
	 */
	public boolean isExcludedFromAnalysis() {
		return isExcludedFromAnalysis;
	}

	/**
	 * @param aExcludedFromAnalysis the excludedFromAnalysis
	 */
	public void setExcludedFromAnalysis(boolean aExcludedFromAnalysis) {
		isExcludedFromAnalysis = aExcludedFromAnalysis;
	}

	/**
	 * Gets protocol solicitation transaction.
	 *
	 * @return protocol solicitation transaction
	 */
	public BCcProtocolSolicitationTransactionEO getProtocolSolicitationTransaction() {
		return protocolSolicitationTransaction;
	}

	/**
	 * Sets protocol solicitation transaction.
	 *
	 * @param aProtocolSolicitationTransaction protocol solicitation transaction
	 */
	public void setProtocolSolicitationTransaction(BCcProtocolSolicitationTransactionEO aProtocolSolicitationTransaction) {
		protocolSolicitationTransaction = aProtocolSolicitationTransaction;
	}

	/**
	 * Gets protocol request solicitation.
	 *
	 * @return protocol request solicitation
	 */
	public BCcProtocolRequestSolicitationEO getProtocolRequestSolicitation() {
		return protocolRequestSolicitation;
	}

	/**
	 * Sets protocol request solicitation.
	 *
	 * @param aProtocolRequestSolicitation protocol request solicitation
	 */
	public void setProtocolRequestSolicitation(BCcProtocolRequestSolicitationEO aProtocolRequestSolicitation) {
		protocolRequestSolicitation = aProtocolRequestSolicitation;
	}

	/**
	 * Gets protocol solicitation car model collection.
	 *
	 * @return the protocol solicitation car model collection
	 */
	public Collection<BCcProtocolSolicitationCarModelEO> getProtocolSolicitationCarModelCollection() {
		return protocolSolicitationCarModelCollection;
	}

	/**
	 * Gets protocol solicitation car pool collection.
	 *
	 * @return the protocol solicitation car pool collection
	 */
	public Collection<BCcProtocolSolicitationCarPoolEO> getProtocolSolicitationCarPoolCollection() {
		return protocolSolicitationCarPoolCollection;
	}

	/**
	 * Gets protocol solicitation document collection.
	 *
	 * @return the protocol solicitation document collection
	 */
	public Collection<BCcProtocolSolicitationDocumentEO> getProtocolSolicitationDocumentCollection() {
		return protocolSolicitationDocumentCollection;
	}

	/**
	 * @return protocol solicitation scoring kpi value collection
	 */
	public Collection<BCcProtocolSolicitationScoringKpiValueEO> getProtocolSolicitationScoringKpiValueCollection() {
		return protocolSolicitationScoringKpiValueCollection;
	}

	/**
	 * @return customer
	 */
	public BCcCustomerEO getCustomer() {
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = getProtocolSolicitationTransaction();
		if (protocolSolicitationTransactionEO != null) {
			return protocolSolicitationTransactionEO.getCustomer();
		}
		return getProtocolRequestSolicitation().getProtocol().getCustomer();
	}
}
