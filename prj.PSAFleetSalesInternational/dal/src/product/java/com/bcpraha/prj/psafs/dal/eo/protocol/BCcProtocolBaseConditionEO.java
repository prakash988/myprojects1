package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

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
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionCcbUsageTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionTcoUsageTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiDataOriginDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionEO}
 * </p>
 * <p>
 * Description: Protocol base condition EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 231 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBaseConditionEO extends BCcCommonPersistentEO implements BCiDataOriginDependentEO, BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE, unique = true)
	private BCcDataId protocolBaseConditionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_CODE_LENGTH)
	private String protocolBaseConditionCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_LENGTH)
	private String protocolBaseConditionName;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	private BCcProtocolTypeEO protocolType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	private BCcCarModelSetEO carModelSet;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.STATE_NULLABLE)
	@Type(type = BCcProtocolBaseConditionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.STATE_NULLABLE)
	private BCnProtocolBaseConditionState state;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.ORIGIN_TYPE_NULLABLE)
	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.ORIGIN_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.ORIGIN_TYPE_LENGTH)
	private BCnDataOriginType originType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DEFAULT_DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DEFAULT_DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DEFAULT_DISCOUNT_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DEFAULT_DISCOUNT_TYPE_LENGTH)
	private BCnDiscountType defaultDiscountType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.TCO_USAGE_TYPE_NULLABLE)
	@Type(type = BCcProtocolBaseConditionTcoUsageTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.TCO_USAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.TCO_USAGE_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.TCO_USAGE_TYPE_LENGTH)
	private BCnProtocolBaseConditionTcoUsageType tcoUsageType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_USAGE_TYPE_NULLABLE)
	@Type(type = BCcProtocolBaseConditionCcbUsageTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_USAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_USAGE_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_USAGE_TYPE_LENGTH)
	private BCnProtocolBaseConditionCcbUsageType ccbUsageType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_CODE_LENGTH)
	private String ccbCode;

	@OneToOne(mappedBy = BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_EO.NEXT_PROTOCOL_BASE_CONDITION)
	private BCcProtocolBaseConditionEO previousProtocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.NEXT_PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.NEXT_PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.NEXT_PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.NEXT_PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO nextProtocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToOne(mappedBy = BCcgEntityMetadata.SCORING_GROUP_PROTOCOL_BASE_CONDITION_EO.PROTOCOL_BASE_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseCondition;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_HISTORY_EO.PROTOCOL_BASE_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_HISTORY_EO.CHANGED_AT + " DESC")
	private final Collection<BCcProtocolBaseConditionHistoryEO> protocolBaseConditionHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_CAR_MODEL_EO.PROTOCOL_BASE_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_CAR_MODEL_EO.SORT_ORDER)
	private final List<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_PROMO_CODE_EO.PROTOCOL_BASE_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final List<BCcProtocolBaseConditionPromoCodeEO> protocolBaseConditionPromoCodeCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_OPTION_EO.PROTOCOL_BASE_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final List<BCcProtocolBaseConditionOptionEO> protocolBaseConditionOptionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_TCO_EO.PROTOCOL_BASE_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final List<BCcProtocolBaseConditionTcoEO> protocolBaseConditionTcoCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_CCB_EO.PROTOCOL_BASE_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final List<BCcProtocolBaseConditionCcbEO> protocolBaseConditionCcbCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_LEASER_EO.PROTOCOL_BASE_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final List<BCcProtocolBaseConditionLeaserEO> protocolBaseConditionLeaserCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolBaseConditionEO}
	 */
	public BCcProtocolBaseConditionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionId();
	}

	/**
	 * @return the protocolBaseConditionId
	 */
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	/**
	 * @return the protocolBaseConditionCode
	 */
	public String getProtocolBaseConditionCode() {
		return protocolBaseConditionCode;
	}

	/**
	 * @param aProtocolBaseConditionCode the protocolBaseConditionCode
	 */
	public void setProtocolBaseConditionCode(String aProtocolBaseConditionCode) {
		protocolBaseConditionCode = aProtocolBaseConditionCode;
	}

	/**
	 * @return the protocolBaseConditionName
	 */
	public String getProtocolBaseConditionName() {
		return protocolBaseConditionName;
	}

	/**
	 * @param aProtocolBaseConditionName the protocolBaseConditionName
	 */
	public void setProtocolBaseConditionName(String aProtocolBaseConditionName) {
		protocolBaseConditionName = aProtocolBaseConditionName;
	}

	/**
	 * @return the protocolType
	 */
	public BCcProtocolTypeEO getProtocolType() {
		return protocolType;
	}

	/**
	 * @param aProtocolType the protocolType to set
	 */
	public void setProtocolType(BCcProtocolTypeEO aProtocolType) {
		protocolType = aProtocolType;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		BCcProtocolTypeEO protocolTypeEO = getProtocolType();
		return protocolTypeEO != null ? protocolTypeEO.getMarketMandant() : null;
	}

	/**
	 * @return the car model set
	 */
	public BCcCarModelSetEO getCarModelSet() {
		return carModelSet;
	}

	/**
	 * @param aCarModelSet the car model set
	 */
	public void setCarModelSet(BCcCarModelSetEO aCarModelSet) {
		carModelSet = aCarModelSet;
	}

	/**
	 * @return the document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * @param aDocument the document
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince to set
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
	 * @param aValidUntil the validUntil to set
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the state
	 */
	public BCnProtocolBaseConditionState getState() {
		return state;
	}

	/**
	 * @param aState state
	 */
	public void setState(BCnProtocolBaseConditionState aState) {
		state = aState;
	}

	/**
	 * @return the origin type
	 */
	@Override
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * @param aOriginType the origin type
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

	/**
	 * @return the defaultDiscountType
	 */
	public BCnDiscountType getDefaultDiscountType() {
		return defaultDiscountType;
	}

	/**
	 * @param aDefaultDiscountType the defaultDiscountType
	 */
	public void setDefaultDiscountType(BCnDiscountType aDefaultDiscountType) {
		defaultDiscountType = aDefaultDiscountType;
	}

	/**
	 * @return the tcoUsageType
	 */
	public BCnProtocolBaseConditionTcoUsageType getTcoUsageType() {
		return tcoUsageType;
	}

	/**
	 * @param aTcoUsageType the tcoUsageType
	 */
	public void setTcoUsageType(BCnProtocolBaseConditionTcoUsageType aTcoUsageType) {
		tcoUsageType = aTcoUsageType;
	}

	/**
	 * @return the ccbUsageType
	 */
	public BCnProtocolBaseConditionCcbUsageType getCcbUsageType() {
		return ccbUsageType;
	}

	/**
	 * @param aCcbUsageType the ccbUsageType
	 */
	public void setCcbUsageType(BCnProtocolBaseConditionCcbUsageType aCcbUsageType) {
		ccbUsageType = aCcbUsageType;
	}

	/**
	 * @return ccb code
	 */
	public String getCcbCode() {
		return ccbCode;
	}

	/**
	 * @param aCcbCode ccb code
	 */
	public void setCcbCode(String aCcbCode) {
		ccbCode = aCcbCode;
	}

	/**
	 * @return the previousProtocolBaseCondition
	 */
	public BCcProtocolBaseConditionEO getPreviousProtocolBaseCondition() {
		return previousProtocolBaseCondition;
	}

	/**
	 * @param aPreviousProtocolBaseCondition the previousProtocolBaseCondition
	 */
	public void setPreviousProtocolBaseCondition(BCcProtocolBaseConditionEO aPreviousProtocolBaseCondition) {
		previousProtocolBaseCondition = aPreviousProtocolBaseCondition;
	}

	/**
	 * @return the nextProtocolBaseCondition
	 */
	public BCcProtocolBaseConditionEO getNextProtocolBaseCondition() {
		return nextProtocolBaseCondition;
	}

	/**
	 * @param aNextProtocolBaseCondition the nextProtocolBaseCondition
	 */
	public void setNextProtocolBaseCondition(BCcProtocolBaseConditionEO aNextProtocolBaseCondition) {
		nextProtocolBaseCondition = aNextProtocolBaseCondition;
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
	 * @return scoring group protocol base condition
	 */
	public BCcScoringGroupProtocolBaseConditionEO getScoringGroupProtocolBaseCondition() {
		return scoringGroupProtocolBaseCondition;
	}

	/**
	 * @param aScoringGroupProtocolBaseCondition scoring group protocol base condition
	 */
	public void setScoringGroupProtocolBaseCondition(BCcScoringGroupProtocolBaseConditionEO aScoringGroupProtocolBaseCondition) {
		scoringGroupProtocolBaseCondition = aScoringGroupProtocolBaseCondition;
	}

	/**
	 * @return protocol base condition history collection
	 */
	public Collection<BCcProtocolBaseConditionHistoryEO> getProtocolBaseConditionHistoryCollection() {
		return protocolBaseConditionHistoryCollection;
	}

	/**
	 * @return the protocolBaseConditionCarModelCollection
	 */
	public List<BCcProtocolBaseConditionCarModelEO> getProtocolBaseConditionCarModelCollection() {
		return protocolBaseConditionCarModelCollection;
	}

	/**
	 * @return the protocolBaseConditionPromoCodeCollection
	 */
	public List<BCcProtocolBaseConditionPromoCodeEO> getProtocolBaseConditionPromoCodeCollection() {
		return protocolBaseConditionPromoCodeCollection;
	}

	/**
	 * @return protocol base condition option collection
	 */
	public List<BCcProtocolBaseConditionOptionEO> getProtocolBaseConditionOptionCollection() {
		return protocolBaseConditionOptionCollection;
	}

	/**
	 * @return protocol base condition ccb collection
	 */
	public List<BCcProtocolBaseConditionCcbEO> getProtocolBaseConditionCcbCollection() {
		return protocolBaseConditionCcbCollection;
	}

	/**
	 * @return protocol base condition tco collection
	 */
	public List<BCcProtocolBaseConditionTcoEO> getProtocolBaseConditionTcoCollection() {
		return protocolBaseConditionTcoCollection;
	}

	/**
	 * @return the protocolBaseConditionLeaserCollection
	 */
	public List<BCcProtocolBaseConditionLeaserEO> getProtocolBaseConditionLeaserCollection() {
		return protocolBaseConditionLeaserCollection;
	}
}
