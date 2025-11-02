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
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolValidityTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringGroupPromoCodeSelectionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringGroupStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringGroupEO}
 * </p>
 * <p>
 * Description: Scoring Group EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 11:40
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringGroupEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId scoringGroupId;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_CODE_NULLABLE, length = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_CODE_LENGTH)
	private String scoringGroupCode;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_NAME_NULLABLE, length = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_NAME_LENGTH)
	private String scoringGroupName;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	private BCcCarModelSetEO carModelSet;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.STATE_NULLABLE)
	@Type(type = BCcScoringGroupStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.STATE_NULLABLE)
	private BCnScoringGroupState state;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SOLICITATION_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SOLICITATION_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SOLICITATION_ORDER_NULLABLE)
	private Integer solicitationOrder;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.IS_AUTOMATIC_SCORING_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.IS_AUTOMATIC_SCORING_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.IS_AUTOMATIC_SCORING_ALLOWED_NULLABLE)
	private boolean isAutomaticScoringAllowed;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.IS_AUTOMATIC_PROTOCOL_APPROVAL_FOR_DEFAULT_LEVEL_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.IS_AUTOMATIC_PROTOCOL_APPROVAL_FOR_DEFAULT_LEVEL_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.IS_AUTOMATIC_PROTOCOL_APPROVAL_FOR_DEFAULT_LEVEL_ALLOWED_NULLABLE)
	private boolean isAutomaticProtocolApprovalForDefaultLevelAllowed;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_PRECISION, scale = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_SCALE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_NULLABLE)
	private BigDecimal minForcedManualSolicitationScoringPointThreshold;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.PROMO_CODE_SELECTION_TYPE_NULLABLE)
	@Type(type = BCcScoringGroupPromoCodeSelectionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.PROMO_CODE_SELECTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.PROMO_CODE_SELECTION_TYPE_NULLABLE)
	private BCnScoringGroupPromoCodeSelectionType promoCodeSelectionType;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.DEFAULT_PROTOCOL_VALIDITY_TYPE_NULLABLE)
	@Type(type = BCcProtocolValidityTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.DEFAULT_PROTOCOL_VALIDITY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.DEFAULT_PROTOCOL_VALIDITY_TYPE_NULLABLE)
	private BCnProtocolValidityType defaultProtocolValidityType;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.SCORING_GROUP_PROTOCOL_TYPE_EO.SCORING_GROUP, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.SCORING_GROUP_PROTOCOL_TYPE_EO.SCORING_LEVEL)
	private final Collection<BCcScoringGroupProtocolTypeEO> scoringGroupProtocolTypeCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_SOLICITATION_ANALYSIS_KPI_EO.SCORING_GROUP, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolSolicitationAnalysisKpiEO> protocolSolicitationAnalysisKpiCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.SCORING_GROUP_CHANGE_REQUEST_EO.SCORING_GROUP, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcScoringGroupChangeRequestEO> scoringGroupChangeRequestCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.SCORING_GROUP_HISTORY_EO.SCORING_GROUP, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.SCORING_GROUP_HISTORY_EO.CHANGED_AT + " DESC")
	private final Collection<BCcScoringGroupHistoryEO> scoringGroupHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcScoringGroupEO}
	 */
	public BCcScoringGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getScoringGroupId();
	}

	@Override
	public BCcDataId getItemId() {
		return getScoringGroupId();
	}

	/**
	 * @return the scoringGroupId
	 */
	public BCcDataId getScoringGroupId() {
		return scoringGroupId;
	}

	/**
	 * @return the marketMandant
	 */
	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	@Override
	public String getItemCode() {
		return getScoringGroupCode();
	}

	/**
	 * @return the scoringGroupCode
	 */
	public String getScoringGroupCode() {
		return scoringGroupCode;
	}

	/**
	 * @param aScoringGroupCode the scoringGroupCode
	 */
	public void setScoringGroupCode(String aScoringGroupCode) {
		scoringGroupCode = aScoringGroupCode;
	}

	@Override
	public String getItemName() {
		return getScoringGroupName();
	}

	/**
	 * @return the scoringGroupName
	 */
	public String getScoringGroupName() {
		return scoringGroupName;
	}

	/**
	 * @param aScoringGroupName the scoringGroupName
	 */
	public void setScoringGroupName(String aScoringGroupName) {
		scoringGroupName = aScoringGroupName;
	}

	/**
	 * @return the carModelSet
	 */
	public BCcCarModelSetEO getCarModelSet() {
		return carModelSet;
	}

	/**
	 * @param aCarModelSet the carModelSet
	 */
	public void setCarModelSet(BCcCarModelSetEO aCarModelSet) {
		carModelSet = aCarModelSet;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the state
	 */
	public BCnScoringGroupState getState() {
		return state;
	}

	/**
	 * @param aState the state
	 */
	public void setState(BCnScoringGroupState aState) {
		state = aState;
	}

	/**
	 * @return the solicitationOrder
	 */
	public Integer getSolicitationOrder() {
		return solicitationOrder;
	}

	/**
	 * @param aSolicitationOrder the solicitationOrder
	 */
	public void setSolicitationOrder(Integer aSolicitationOrder) {
		solicitationOrder = aSolicitationOrder;
	}

	/**
	 * @return the automaticScoringAllowed
	 */
	public boolean isAutomaticScoringAllowed() {
		return isAutomaticScoringAllowed;
	}

	/**
	 * @param aAutomaticScoringAllowed the automaticScoringAllowed
	 */
	public void setAutomaticScoringAllowed(boolean aAutomaticScoringAllowed) {
		isAutomaticScoringAllowed = aAutomaticScoringAllowed;
	}

	/**
	 * @return the automaticProtocolApprovalForDefaultLevelAllowed
	 */
	public boolean isAutomaticProtocolApprovalForDefaultLevelAllowed() {
		return isAutomaticProtocolApprovalForDefaultLevelAllowed;
	}

	/**
	 * @param aAutomaticProtocolApprovalForDefaultLevelAllowed the automaticProtocolApprovalForDefaultLevelAllowed
	 */
	public void setAutomaticProtocolApprovalForDefaultLevelAllowed(boolean aAutomaticProtocolApprovalForDefaultLevelAllowed) {
		isAutomaticProtocolApprovalForDefaultLevelAllowed = aAutomaticProtocolApprovalForDefaultLevelAllowed;
	}

	/**
	 * @return the minForcedManualSolicitationScoringPointThreshold
	 */
	public BigDecimal getMinForcedManualSolicitationScoringPointThreshold() {
		return minForcedManualSolicitationScoringPointThreshold;
	}

	/**
	 * @param aMinForcedManualSolicitationScoringPointThreshold the minForcedManualSolicitationScoringPointThreshold
	 */
	public void setMinForcedManualSolicitationScoringPointThreshold(BigDecimal aMinForcedManualSolicitationScoringPointThreshold) {
		minForcedManualSolicitationScoringPointThreshold = aMinForcedManualSolicitationScoringPointThreshold;
	}

	/**
	 * @return the promoCodeSelectionType
	 */
	public BCnScoringGroupPromoCodeSelectionType getPromoCodeSelectionType() {
		return promoCodeSelectionType;
	}

	/**
	 * @param aPromoCodeSelectionType the promoCodeSelectionType
	 */
	public void setPromoCodeSelectionType(BCnScoringGroupPromoCodeSelectionType aPromoCodeSelectionType) {
		promoCodeSelectionType = aPromoCodeSelectionType;
	}

	/**
	 * @return the defaultProtocolValidityType
	 */
	public BCnProtocolValidityType getDefaultProtocolValidityType() {
		return defaultProtocolValidityType;
	}

	/**
	 * @param aDefaultProtocolValidityType the defaultProtocolValidityType
	 */
	public void setDefaultProtocolValidityType(BCnProtocolValidityType aDefaultProtocolValidityType) {
		defaultProtocolValidityType = aDefaultProtocolValidityType;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the scoringGroupProtocolTypeCollection
	 */
	public Collection<BCcScoringGroupProtocolTypeEO> getScoringGroupProtocolTypeCollection() {
		return scoringGroupProtocolTypeCollection;
	}

	/**
	 * @return protocol solicitation analysis kpi collection
	 */
	public Collection<BCcProtocolSolicitationAnalysisKpiEO> getProtocolSolicitationAnalysisKpiCollection() {
		return protocolSolicitationAnalysisKpiCollection;
	}

	/**
	 * @return scoring group change request collection
	 */
	public Collection<BCcScoringGroupChangeRequestEO> getScoringGroupChangeRequestCollection() {
		return scoringGroupChangeRequestCollection;
	}

	/**
	 * @return scoring group history collection
	 */
	public Collection<BCcScoringGroupHistoryEO> getScoringGroupHistoryCollection() {
		return scoringGroupHistoryCollection;
	}
}