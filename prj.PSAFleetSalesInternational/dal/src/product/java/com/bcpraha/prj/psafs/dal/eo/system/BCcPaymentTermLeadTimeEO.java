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
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeEO}
 * </p>
 * <p>
 * Description: Payment term lead time EO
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
@Table(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.SEQUENCE_NAME)
})
public class BCcPaymentTermLeadTimeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE, unique = true)
	private BCcDataId paymentTermLeadTimeId;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_CODE_NULLABLE, length = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_CODE_LENGTH)
	private String paymentTermLeadTimeCode;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.LEAD_TIME_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.LEAD_TIME_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.LEAD_TIME_IN_DAYS_NULLABLE)
	private Integer leadTimeInDays;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PAYMENT_TERM_LEAD_TIME_RESTRICTION_EO.PAYMENT_TERM_LEAD_TIME, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPaymentTermLeadTimeRestrictionEO> paymentTermLeadTimeRestrictionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPaymentTermLeadTimeEO}
	 */
	public BCcPaymentTermLeadTimeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPaymentTermLeadTimeId();
	}

	/**
	 * @return the paymentTermLeadTimeId
	 */
	public BCcDataId getPaymentTermLeadTimeId() {
		return paymentTermLeadTimeId;
	}

	/**
	 * @return the paymentTermLeadTimeCode
	 */
	public String getPaymentTermLeadTimeCode() {
		return paymentTermLeadTimeCode;
	}

	/**
	 * @param aPaymentTermLeadTimeCode the paymentTermLeadTimeCode
	 */
	public void setPaymentTermLeadTimeCode(String aPaymentTermLeadTimeCode) {
		paymentTermLeadTimeCode = aPaymentTermLeadTimeCode;
	}

	/**
	 * @return the leadTimeInDays
	 */
	public Integer getLeadTimeInDays() {
		return leadTimeInDays;
	}

	/**
	 * @param aLeadTimeInDays the leadTimeInDays
	 */
	public void setLeadTimeInDays(Integer aLeadTimeInDays) {
		leadTimeInDays = aLeadTimeInDays;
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
	 * @return the paymentTermLeadTimeRestrictionCollection
	 */
	public Collection<BCcPaymentTermLeadTimeRestrictionEO> getPaymentTermLeadTimeRestrictionCollection() {
		return paymentTermLeadTimeRestrictionCollection;
	}
}
