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
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionHistoryEO}
 * </p>
 * <p>
 * Description: protocol base condition history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/4/2021 1:38 PM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBaseConditionHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId protocolBaseConditionHistoryId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	private BCcProtocolTypeEO protocolType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	private BCcCarModelSetEO carModelSet;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_NAME_LENGTH)
	private String protocolBaseConditionName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.STATE_NULLABLE)
	@Type(type = BCcProtocolBaseConditionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.STATE_NULLABLE)
	private BCnProtocolBaseConditionState state;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.DEFAULT_DISCOUNT_TYPE_NULLABLE)
	@Type(type = BCcDiscountTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.DEFAULT_DISCOUNT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.DEFAULT_DISCOUNT_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.DEFAULT_DISCOUNT_TYPE_LENGTH)
	private BCnDiscountType defaultDiscountType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_EO.PROTOCOL_BASE_CONDITION_HISTORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolBaseConditionPromoCodeHistoryEO> protocolBaseConditionPromoCodeHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolBaseConditionHistoryEO}
	 */
	public BCcProtocolBaseConditionHistoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionHistoryId();
	}

	/**
	 * @return protocol base condition history
	 */
	public BCcDataId getProtocolBaseConditionHistoryId() {
		return protocolBaseConditionHistoryId;
	}

	/**
	 * @return protocol base condition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * @param aProtocolBaseCondition protocol base condition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * @return protocol type
	 */
	public BCcProtocolTypeEO getProtocolType() {
		return protocolType;
	}

	/**
	 * @param aProtocolType protocol type
	 */
	public void setProtocolType(BCcProtocolTypeEO aProtocolType) {
		protocolType = aProtocolType;
	}

	/**
	 * @return car model set
	 */
	public BCcCarModelSetEO getCarModelSet() {
		return carModelSet;
	}

	/**
	 * @param aCarModelSet car model set
	 */
	public void setCarModelSet(BCcCarModelSetEO aCarModelSet) {
		carModelSet = aCarModelSet;
	}

	/**
	 * @return document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * @param aDocument document
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}

	/**
	 * @return protocol base condition name
	 */
	public String getProtocolBaseConditionName() {
		return protocolBaseConditionName;
	}

	/**
	 * @param aProtocolBaseConditionName protocol base condition name
	 */
	public void setProtocolBaseConditionName(String aProtocolBaseConditionName) {
		protocolBaseConditionName = aProtocolBaseConditionName;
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
	 * @return state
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
	 * @return the protocolBaseConditionPromoCodeHistoryCollection
	 */
	public Collection<BCcProtocolBaseConditionPromoCodeHistoryEO> getProtocolBaseConditionPromoCodeHistoryCollection() {
		return protocolBaseConditionPromoCodeHistoryCollection;
	}

}
