package com.bcpraha.prj.sdbp.dal.eo.customer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryIncentiveType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.customer.BCcCustomerCategoryIncentiveTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureItemEO}
 * </p>
 * <p>
 * Description: customer category structure item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/16/2019 3:56 PM
 */

@Entity
@Table(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryStructureItemEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureItemId;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	private BCcCustomerCategoryStructureEO customerCategoryStructure;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO parentCustomerCategory;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CLUSTER_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE)
	private BCcCustomerClusterEO customerCluster;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	private BCcCustomerCategoryKpiEO customerCategoryKpi;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE, length = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_NAME_LENGTH)
	private String customerCategoryName;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	private String customerCategoryCode;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_INTERNAL_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_INTERNAL_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_INTERNAL_NULLABLE)
	private boolean isInternal;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_DEMO_CAR_CUSTOMER_CATEGORY_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_DEMO_CAR_CUSTOMER_CATEGORY_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_DEMO_CAR_CUSTOMER_CATEGORY_NULLABLE)
	private boolean isDemoCarCustomerCategory;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_DEFAULT_PLANNING_CC_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_DEFAULT_PLANNING_CC_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_DEFAULT_PLANNING_CC_NULLABLE)
	private boolean isDefaultPlanningCustomerCategory;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.INCENTIVE_TYPE_NULLABLE)
	@Type(type = BCcCustomerCategoryIncentiveTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.INCENTIVE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.INCENTIVE_TYPE_NULLABLE)
	private BCnCustomerCategoryIncentiveType incentiveType;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_PUBLISHED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_PUBLISHED_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.IS_PUBLISHED_NULLABLE)
	private boolean published;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs{@link BCcCustomerCategoryStructureItemEO}
	 */
	public BCcCustomerCategoryStructureItemEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryStructureItemId();
	}

	/**
	 * @return customer category structure item id
	 */
	public BCcDataId getCustomerCategoryStructureItemId() {
		return customerCategoryStructureItemId;
	}

	/**
	 * @return customer category structure
	 */
	public BCcCustomerCategoryStructureEO getCustomerCategoryStructure() {
		return customerCategoryStructure;
	}

	/**
	 * @param aCustomerCategoryStructure customer category structure
	 */
	public void setCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructure) {
		customerCategoryStructure = aCustomerCategoryStructure;
	}

	/**
	 * @return customer category
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @param aCustomerCategory customer category
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}

	/**
	 * @return the customerCluster
	 */
	public BCcCustomerClusterEO getCustomerCluster() {
		return customerCluster;
	}

	/**
	 * @param aCustomerCluster the customerCluster
	 */
	public void setCustomerCluster(BCcCustomerClusterEO aCustomerCluster) {
		customerCluster = aCustomerCluster;
	}

	/**
	 * @return parent customer category
	 */
	public BCcCustomerCategoryEO getParentCustomerCategory() {
		return parentCustomerCategory;
	}

	/**
	 * @param aParentCustomerCategory parent customer category
	 */
	public void setParentCustomerCategory(BCcCustomerCategoryEO aParentCustomerCategory) {
		parentCustomerCategory = aParentCustomerCategory;
	}

	/**
	 * @return the customerCategoryKPIId
	 */
	public BCcCustomerCategoryKpiEO getCustomerCategoryKpi() {
		return customerCategoryKpi;
	}

	/**
	 * @param aCustomerCategoryKpiId the customerCategoryKPIId
	 */
	public void setCustomerCategoryKpi(BCcCustomerCategoryKpiEO aCustomerCategoryKpiId) {
		customerCategoryKpi = aCustomerCategoryKpiId;
	}

	/**
	 * @return customer category name
	 */
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @param aCustomerCategoryName customer category name
	 */
	public void setCustomerCategoryName(String aCustomerCategoryName) {
		customerCategoryName = aCustomerCategoryName;
	}

	/**
	 * @return customer category code
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @param aCustomerCategoryCode customer category code
	 */
	public void setCustomerCategoryCode(String aCustomerCategoryCode) {
		customerCategoryCode = aCustomerCategoryCode;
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
	 * @return the internal
	 */
	public boolean isInternal() {
		return isInternal;
	}

	/**
	 * @param aInternal the internal
	 */
	public void setInternal(boolean aInternal) {
		isInternal = aInternal;
	}

	/**
	 * @return the demoCarCustomerCategory
	 */
	public boolean isDemoCarCustomerCategory() {
		return isDemoCarCustomerCategory;
	}

	/**
	 * @param aDemoCarCustomerCategory the demoCarCustomerCategory
	 */
	public void setDemoCarCustomerCategory(boolean aDemoCarCustomerCategory) {
		isDemoCarCustomerCategory = aDemoCarCustomerCategory;
	}

	/**
	 * @return the defaultPlanningCustomerCategory
	 */
	public boolean isDefaultPlanningCustomerCategory() {
		return isDefaultPlanningCustomerCategory;
	}

	/**
	 * @param aDefaultPlanningCustomerCategory the defaultPlanningCustomerCategory
	 */
	public void setDefaultPlanningCustomerCategory(boolean aDefaultPlanningCustomerCategory) {
		isDefaultPlanningCustomerCategory = aDefaultPlanningCustomerCategory;
	}

	/**
	 * @return the incentiveType
	 */
	public BCnCustomerCategoryIncentiveType getIncentiveType() {
		return incentiveType;
	}

	/**
	 * @param aIncentiveType the incentiveType
	 */
	public void setIncentiveType(BCnCustomerCategoryIncentiveType aIncentiveType) {
		incentiveType = aIncentiveType;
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
	 * @return published
	 */
	public boolean isPublished() {
		return published;
	}

	/**
	 * @param aPublished published
	 */
	public void setPublished(boolean aPublished) {
		published = aPublished;
	}

	/**
	 * @return active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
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
}
