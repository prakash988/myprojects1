package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLocalizedEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceKeyEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeTypeEO}
 * </p>
 * <p>
 * Description: Payment term lead time type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 12:59
 */
@Entity
@Table(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcPaymentTermLeadTimeTypeEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiLocalizedEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId paymentTermLeadTimeTypeId;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_CODE_NULLABLE, length = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_CODE_LENGTH)
	private String paymentTermLeadTimeTypeCode;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE, length = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_LENGTH)
	private String paymentTermLeadTimeTypeName;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.RESOURCE_KEY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.RESOURCE_KEY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.RESOURCE_KEY_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.RESOURCE_KEY_ID_NULLABLE)
	private BCcResourceKeyEO resourceKey;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_EO.PAYMENT_TERM_LEAD_TIME_TYPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPaymentTermLeadTimeTypeRestrictionEO> paymentTermLeadTimeTypeRestrictionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPaymentTermLeadTimeTypeEO}
	 */
	public BCcPaymentTermLeadTimeTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPaymentTermLeadTimeTypeId();
	}

	/**
	 * @return the paymentTermLeadTimeTypeId
	 */
	public BCcDataId getPaymentTermLeadTimeTypeId() {
		return paymentTermLeadTimeTypeId;
	}

	@Override
	public BCcDataId getItemId() {
		return getPaymentTermLeadTimeTypeId();
	}

	@Override
	public String getItemCode() {
		return getPaymentTermLeadTimeTypeCode();
	}

	@Override
	public String getItemName() {
		return getPaymentTermLeadTimeTypeName();
	}

	@Override
	public String getDefaultLocalizedValue() {
		return getPaymentTermLeadTimeTypeName();
	}

	/**
	 * @return the paymentTermLeadTimeTypeCode
	 */
	public String getPaymentTermLeadTimeTypeCode() {
		return paymentTermLeadTimeTypeCode;
	}

	/**
	 * @param aPaymentTermLeadTimeTypeCode the paymentTermLeadTimeTypeCode
	 */
	public void setPaymentTermLeadTimeTypeCode(String aPaymentTermLeadTimeTypeCode) {
		paymentTermLeadTimeTypeCode = aPaymentTermLeadTimeTypeCode;
	}

	/**
	 * @return the paymentTermLeadTimeTypeName
	 */
	public String getPaymentTermLeadTimeTypeName() {
		return paymentTermLeadTimeTypeName;
	}

	/**
	 * @param aPaymentTermLeadTimeTypeName the paymentTermLeadTimeTypeName
	 */
	public void setPaymentTermLeadTimeTypeName(String aPaymentTermLeadTimeTypeName) {
		paymentTermLeadTimeTypeName = aPaymentTermLeadTimeTypeName;
	}

	/**
	 * @return resource key
	 */
	public BCcResourceKeyEO getResourceKey() {
		return resourceKey;
	}

	/**
	 * @param aResourceKey resource key
	 */
	public void setResourceKey(BCcResourceKeyEO aResourceKey) {
		resourceKey = aResourceKey;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @param aDefault the default
	 */
	public void setDefault(boolean aDefault) {
		isDefault = aDefault;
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
	 * @return the paymentTermLeadTimeTypeRestrictionCollection
	 */
	public Collection<BCcPaymentTermLeadTimeTypeRestrictionEO> getPaymentTermLeadTimeTypeRestrictionCollection() {
		return paymentTermLeadTimeTypeRestrictionCollection;
	}

}
