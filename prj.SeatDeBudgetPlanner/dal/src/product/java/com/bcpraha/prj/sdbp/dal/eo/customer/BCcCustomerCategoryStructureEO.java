package com.bcpraha.prj.sdbp.dal.eo.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.customer.BCcCustomerCategoryStructureStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureEO}
 * </p>
 * <p>
 * Description: Customer category structure EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8 /1/2019 9:01 AM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryStructureEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_NULLABLE, unique = true)
	private BCcDataId customerCategoryStructureId;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_NAME_NULLABLE, length = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_NAME_LENGTH)
	private String customerCategoryStructureName;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_CODE_NULLABLE, length = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_CODE_LENGTH)
	private String customerCategoryStructureCode;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.MAJOR_VERSION_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.MAJOR_VERSION_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.MAJOR_VERSION_NULLABLE)
	private Integer majorVersion;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.MINOR_VERSION_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.MINOR_VERSION_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.MINOR_VERSION_NULLABLE)
	private Integer minorVersion;

	@Formula("resolveCcsVersion(" + BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.YEAR_FIELD_NAME + ", "
			+ BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.MAJOR_VERSION_FIELD_NAME + "," + BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.MINOR_VERSION_FIELD_NAME
			+ " )")
	private String customerCategoryStructureVersion;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCustomerCategoryStructureStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.STATE_NULLABLE)
	private BCnCustomerCategoryStructureState customerCategoryStructureState;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CATEGORY_STRUCTURE_ITEM_EO.CUSTOMER_CATEGORY_STRUCTURE, fetch = FetchType.LAZY)
	private final Collection<BCcCustomerCategoryStructureItemEO> customerCategoryStructureItemCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CATEGORY_STRUCTURE_COMPATIBILITY_EO.CUSTOMER_CATEGORY_STRUCTURE, fetch = FetchType.LAZY)
	private final Collection<BCcCustomerCategoryStructureCompatibilityEO> customerCategoryStructureCompatibilityCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerCategoryStructureEO}
	 */
	public BCcCustomerCategoryStructureEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryStructureId();
	}

	/**
	 * Gets customer category structure id.
	 *
	 * @return the customerCategoryStructureId
	 */
	public BCcDataId getCustomerCategoryStructureId() {
		return customerCategoryStructureId;
	}

	/**
	 * Gets customer category structure name.
	 *
	 * @return the customerCategoryStructureName
	 */
	public String getCustomerCategoryStructureName() {
		return customerCategoryStructureName;
	}

	/**
	 * Sets customer category structure name.
	 *
	 * @param aCustomerCategoryStructureName the customerCategoryStructureName
	 */
	public void setCustomerCategoryStructureName(String aCustomerCategoryStructureName) {
		customerCategoryStructureName = aCustomerCategoryStructureName;
	}

	/**
	 * Gets customer category structure code.
	 *
	 * @return the customerCategoryStructureCode
	 */
	public String getCustomerCategoryStructureCode() {
		return customerCategoryStructureCode;
	}

	/**
	 * Sets customer category structure code.
	 *
	 * @param aCustomerCategoryStructureCode the customerCategoryStructureCode
	 */
	public void setCustomerCategoryStructureCode(String aCustomerCategoryStructureCode) {
		customerCategoryStructureCode = aCustomerCategoryStructureCode;
	}

	/**
	 * Gets year.
	 *
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * Sets year.
	 *
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * Gets major version.
	 *
	 * @return the major version
	 */
	public Integer getMajorVersion() {
		return majorVersion;
	}

	/**
	 * Sets major version.
	 *
	 * @param aMajorVersion the major version
	 */
	public void setMajorVersion(Integer aMajorVersion) {
		majorVersion = aMajorVersion;
	}

	/**
	 * Gets minor version.
	 *
	 * @return the minor version
	 */
	public Integer getMinorVersion() {
		return minorVersion;
	}

	/**
	 * Sets minor version.
	 *
	 * @param aMinorVersion the minor version
	 */
	public void setMinorVersion(Integer aMinorVersion) {
		minorVersion = aMinorVersion;
	}

	/**
	 * @return version
	 */
	public String getCustomerCategoryStructureVersion() {
		return customerCategoryStructureVersion;
	}

	/**
	 * Gets customer category structure state.
	 *
	 * @return the customerCategoryStructureState
	 */
	public BCnCustomerCategoryStructureState getCustomerCategoryStructureState() {
		return customerCategoryStructureState;
	}

	/**
	 * Sets customer category structure state.
	 *
	 * @param aCustomerCategoryStructureState the customerCategoryStructureState
	 */
	public void setCustomerCategoryStructureState(BCnCustomerCategoryStructureState aCustomerCategoryStructureState) {
		customerCategoryStructureState = aCustomerCategoryStructureState;
	}

	/**
	 * Is active boolean.
	 *
	 * @return thective
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Sets active.
	 *
	 * @param aActive thective
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Sets valid since.
	 *
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until.
	 *
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * Gets created by.
	 *
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * Sets created by.
	 *
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * Gets created at.
	 *
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets created at.
	 *
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * Gets changed by.
	 *
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * Gets customer category structure item collection.
	 *
	 * @return customer category structure item collection
	 */
	public Collection<BCcCustomerCategoryStructureItemEO> getCustomerCategoryStructureItemCollection() {
		return customerCategoryStructureItemCollection;
	}

	/**
	 * Gets customer category structure compatibility collection.
	 *
	 * @return the customerCategoryStructureCompatibilityCollection
	 */
	public Collection<BCcCustomerCategoryStructureCompatibilityEO> getCustomerCategoryStructureCompatibilityCollection() {
		return customerCategoryStructureCompatibilityCollection;
	}

}
