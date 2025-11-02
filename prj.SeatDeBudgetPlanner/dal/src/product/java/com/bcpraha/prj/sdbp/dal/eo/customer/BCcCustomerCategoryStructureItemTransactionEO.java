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
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureItemTransactionEO}
 * </p>
 * <p>
 * Description: Customer category structure item TRN entity object
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 8 /1/2023 2:54 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryStructureItemTransactionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ITEM_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ITEM_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ITEM_TRN_ID_NULLABLE)
	private BCcDataId customerCategoryStructureItemTransactionId;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE)
	private BCcCustomerCategoryStructureItemEO customerCategoryStructureItem;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	private BCcCustomerCategoryStructureEO customerCategoryStructure;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO parentCustomerCategory;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CLUSTER_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE)
	private BCcCustomerClusterEO customerCluster;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CUSTOMER_CATEGORY_KPI_ID_NULLABLE)
	private BCcCustomerCategoryKpiEO customerCategoryKpi;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_INTERNAL_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_INTERNAL_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_INTERNAL_NULLABLE)
	private Boolean isInternal;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_DEMO_CAR_CUSTOMER_CATEGORY_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_DEMO_CAR_CUSTOMER_CATEGORY_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_DEMO_CAR_CUSTOMER_CATEGORY_NULLABLE)
	private Boolean isDemoCarCustomerCategory;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_DEFAULT_PLANNING_CC_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_DEFAULT_PLANNING_CC_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_DEFAULT_PLANNING_CC_NULLABLE)
	private Boolean isDefaultPlanningCustomerCategory;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.INCENTIVE_TYPE_NULLABLE)
	@Type(type = BCcCustomerCategoryIncentiveTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.INCENTIVE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.INCENTIVE_TYPE_NULLABLE)
	private BCnCustomerCategoryIncentiveType incentiveType;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_PUBLISHED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_PUBLISHED_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_PUBLISHED_NULLABLE)
	private Boolean isPublished;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.ACTIVE_NULLABLE)
	private Boolean active;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs{@link BCcCustomerCategoryStructureItemTransactionEO}
	 */
	public BCcCustomerCategoryStructureItemTransactionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryStructureItemTransactionId();
	}

	/**
	 * Gets customer category structure item trn id.
	 *
	 * @return the ccStructureItemTrnId
	 */
	public BCcDataId getCustomerCategoryStructureItemTransactionId() {
		return customerCategoryStructureItemTransactionId;
	}

	/**
	 * Gets customer category structure item.
	 *
	 * @return the customerCategoryStructureItem
	 */
	public BCcCustomerCategoryStructureItemEO getCustomerCategoryStructureItem() {
		return customerCategoryStructureItem;
	}

	/**
	 * Sets customer category structure item.
	 *
	 * @param aCustomerCategoryStructureItem the customerCategoryStructureItem
	 */
	public void setCustomerCategoryStructureItem(BCcCustomerCategoryStructureItemEO aCustomerCategoryStructureItem) {
		customerCategoryStructureItem = aCustomerCategoryStructureItem;
	}

	/**
	 * Gets customer category structure.
	 *
	 * @return the customerCategoryStructure
	 */
	public BCcCustomerCategoryStructureEO getCustomerCategoryStructure() {
		return customerCategoryStructure;
	}

	/**
	 * Sets customer category structure.
	 *
	 * @param aCustomerCategoryStructure the customerCategoryStructure
	 */
	public void setCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructure) {
		customerCategoryStructure = aCustomerCategoryStructure;
	}

	/**
	 * Gets customer category.
	 *
	 * @return the customerCategory
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * Sets customer category.
	 *
	 * @param aCustomerCategory the customerCategory
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}

	/**
	 * Gets transaction.
	 *
	 * @return the transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * Sets transaction.
	 *
	 * @param aTransaction the transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * Gets parent customer category.
	 *
	 * @return the parentCustomerCategory
	 */
	public BCcCustomerCategoryEO getParentCustomerCategory() {
		return parentCustomerCategory;
	}

	/**
	 * Sets parent customer category.
	 *
	 * @param aParentCustomerCategory the parentCustomerCategory
	 */
	public void setParentCustomerCategory(BCcCustomerCategoryEO aParentCustomerCategory) {
		parentCustomerCategory = aParentCustomerCategory;
	}

	/**
	 * Gets customer cluster.
	 *
	 * @return the customer cluster
	 */
	public BCcCustomerClusterEO getCustomerCluster() {
		return customerCluster;
	}

	/**
	 * Sets customer cluster.
	 *
	 * @param aCustomerCluster the customer cluster
	 */
	public void setCustomerCluster(BCcCustomerClusterEO aCustomerCluster) {
		customerCluster = aCustomerCluster;
	}

	/**
	 * Gets customer category kpi.
	 *
	 * @return the customerCategoryKpi
	 */
	public BCcCustomerCategoryKpiEO getCustomerCategoryKpi() {
		return customerCategoryKpi;
	}

	/**
	 * Sets customer category kpi.
	 *
	 * @param aCustomerCategoryKpi the customerCategoryKpi
	 */
	public void setCustomerCategoryKpi(BCcCustomerCategoryKpiEO aCustomerCategoryKpi) {
		customerCategoryKpi = aCustomerCategoryKpi;
	}

	/**
	 * Gets description.
	 *
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets description.
	 *
	 * @param aDescription the description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * Gets internal.
	 *
	 * @return the internal
	 */
	public Boolean getInternal() {
		return isInternal;
	}

	/**
	 * Sets internal.
	 *
	 * @param aInternal the internal
	 */
	public void setInternal(Boolean aInternal) {
		isInternal = aInternal;
	}

	/**
	 * Gets demo car customer category.
	 *
	 * @return the demoCarCustomerCategory
	 */
	public Boolean getDemoCarCustomerCategory() {
		return isDemoCarCustomerCategory;
	}

	/**
	 * Sets demo car customer category.
	 *
	 * @param aDemoCarCustomerCategory the demoCarCustomerCategory
	 */
	public void setDemoCarCustomerCategory(Boolean aDemoCarCustomerCategory) {
		isDemoCarCustomerCategory = aDemoCarCustomerCategory;
	}

	/**
	 * Gets default planning customer category.
	 *
	 * @return the default planning customer category
	 */
	public Boolean getDefaultPlanningCustomerCategory() {
		return isDefaultPlanningCustomerCategory;
	}

	/**
	 * Sets default planning customer category.
	 *
	 * @param aDefaultPlanningCustomerCategory the default planning customer category
	 */
	public void setDefaultPlanningCustomerCategory(Boolean aDefaultPlanningCustomerCategory) {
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
	 * Gets published.
	 *
	 * @return the published
	 */
	public Boolean getPublished() {
		return isPublished;
	}

	/**
	 * Sets published.
	 *
	 * @param aPublished the published
	 */
	public void setPublished(Boolean aPublished) {
		isPublished = aPublished;
	}

	/**
	 * Gets active.
	 *
	 * @return thective
	 */
	public Boolean getActive() {
		return active;
	}

	/**
	 * Sets active.
	 *
	 * @param aActive thective
	 */
	public void setActive(Boolean aActive) {
		active = aActive;
	}

	/**
	 * Gets sort order.
	 *
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * Is deleted boolean.
	 *
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * Gets original change date.
	 *
	 * @return the originalChangeDate
	 */
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	/**
	 * Sets original change date.
	 *
	 * @param aOriginalChangeDate the originalChangeDate
	 */
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}
}
