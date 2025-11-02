package com.bcpraha.prj.psafs.dal.eo.bonus;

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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusExcludedCustomerEO}
 * </p>
 * <p>
 * Description: Bonus excluded customer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 10:40
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusExcludedCustomerEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_ID_NULLABLE, unique = true)
	private BCcDataId bonusExcludedCustomerId;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUSION_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUSION_ID_NULLABLE)
	private BCcBonusExclusionEO bonusExclusion;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_CODE_LENGTH)
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_CODE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_CODE_NULLABLE, length = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.BONUS_EXCLUDED_CUSTOMER_CODE_LENGTH)
	private String bonusExcludedCustomerCode;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_EXCLUDED_CUSTOMER_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_BONUS_EXCLUDED_CUSTOMER_EO.BONUS_EXCLUDED_CUSTOMER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalBonusExcludedCustomerEO> externalBonusExcludedCustomerCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getBonusExcludedCustomerId();
	}

	/**
	 * Gets bonus excluded customer ID.
	 *
	 * @return the bonus excluded customer ID
	 */
	public BCcDataId getBonusExcludedCustomerId() {
		return bonusExcludedCustomerId;
	}

	/**
	 * Gets bonus exclusion.
	 *
	 * @return the bonus exclusion
	 */
	public BCcBonusExclusionEO getBonusExclusion() {
		return bonusExclusion;
	}

	/**
	 * Sets bonus exclusion.
	 *
	 * @param aBonusExclusion the bonus exclusion
	 */
	public void setBonusExclusion(BCcBonusExclusionEO aBonusExclusion) {
		bonusExclusion = aBonusExclusion;
	}

	/**
	 * Gets customer.
	 *
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * Sets customer.
	 *
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the bonusExcludedCustomerCode
	 */
	public String getBonusExcludedCustomerCode() {
		return bonusExcludedCustomerCode;
	}

	/**
	 * @param aBonusExcludedCustomerCode the bonusExcludedCustomerCode
	 */
	public void setBonusExcludedCustomerCode(String aBonusExcludedCustomerCode) {
		bonusExcludedCustomerCode = aBonusExcludedCustomerCode;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * @return the createdByUserName
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdByUserName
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
	 * @return the changedByUserName
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedByUserName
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
	 * @return external bonus excluded customer collection
	 */
	public Collection<BCcExternalBonusExcludedCustomerEO> getExternalBonusExcludedCustomerCollection() {
		return externalBonusExcludedCustomerCollection;
	}
}
