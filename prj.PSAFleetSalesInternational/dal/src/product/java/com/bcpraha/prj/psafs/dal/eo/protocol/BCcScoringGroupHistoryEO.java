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
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringGroupHistoryEO}
 * </p>
 * <p>
 * Description: Scoring group history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.12.2023 15:59
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringGroupHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_HISTORY_ID_FIELD_NAME))
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId scoringGroupHistoryId;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_ID_NULLABLE)
	private BCcScoringGroupEO scoringGroup;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_NAME_NULLABLE, length = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SCORING_GROUP_NAME_LENGTH)
	private String scoringGroupName;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	private BCcCarModelSetEO carModelSet;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.STATE_NULLABLE)
	@Type(type = BCcScoringGroupStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.STATE_NULLABLE)
	private BCnScoringGroupState state;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SOLICITATION_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SOLICITATION_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.SOLICITATION_ORDER_NULLABLE)
	private Integer solicitationOrder;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.IS_AUTOMATIC_SCORING_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.IS_AUTOMATIC_SCORING_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.IS_AUTOMATIC_SCORING_ALLOWED_NULLABLE)
	private boolean isAutomaticScoringAllowed;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.IS_AUTOMATIC_PROTOCOL_APPROVAL_FOR_DEFAULT_LEVEL_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.IS_AUTOMATIC_PROTOCOL_APPROVAL_FOR_DEFAULT_LEVEL_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.IS_AUTOMATIC_PROTOCOL_APPROVAL_FOR_DEFAULT_LEVEL_ALLOWED_NULLABLE)
	private boolean isAutomaticProtocolApprovalForDefaultLevelAllowed;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_PRECISION, scale = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_SCALE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.MIN_FORCED_MANUAL_SOLICITATION_SCORING_POINT_THRESHOLD_NULLABLE)
	private BigDecimal minForcedManualSolicitationScoringPointThreshold;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.PROMO_CODE_SELECTION_TYPE_NULLABLE)
	@Type(type = BCcScoringGroupPromoCodeSelectionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.PROMO_CODE_SELECTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.PROMO_CODE_SELECTION_TYPE_NULLABLE)
	private BCnScoringGroupPromoCodeSelectionType promoCodeSelectionType;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.DEFAULT_PROTOCOL_VALIDITY_TYPE_NULLABLE)
	@Type(type = BCcProtocolValidityTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.DEFAULT_PROTOCOL_VALIDITY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.DEFAULT_PROTOCOL_VALIDITY_TYPE_NULLABLE)
	private BCnProtocolValidityType defaultProtocolValidityType;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.SCORING_GROUP_PROTOCOL_TYPE_HISTORY_EO.SCORING_GROUP_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcScoringGroupProtocolTypeHistoryEO> scoringGroupProtocolTypeHistoryCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getScoringGroupHistoryId();
	}

	/**
	 * @return the scoringGroupHistoryId
	 */
	public BCcDataId getScoringGroupHistoryId() {
		return scoringGroupHistoryId;
	}

	/**
	 * @return the scoringGroup
	 */
	public BCcScoringGroupEO getScoringGroup() {
		return scoringGroup;
	}

	/**
	 * @param aScoringGroup the scoringGroup
	 */
	public void setScoringGroup(BCcScoringGroupEO aScoringGroup) {
		scoringGroup = aScoringGroup;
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
	 * @return the scoringGroupProtocolTypeHistoryCollection
	 */
	public Collection<BCcScoringGroupProtocolTypeHistoryEO> getScoringGroupProtocolTypeHistoryCollection() {
		return scoringGroupProtocolTypeHistoryCollection;
	}
}
