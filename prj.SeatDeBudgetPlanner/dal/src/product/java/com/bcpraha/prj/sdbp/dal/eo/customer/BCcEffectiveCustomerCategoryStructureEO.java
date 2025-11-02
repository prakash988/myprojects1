package com.bcpraha.prj.sdbp.dal.eo.customer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryIncentiveType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.customer.BCcCustomerCategoryIncentiveTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcEffectiveCustomerCategoryStructureEO}
 * </p>
 * <p>
 * Description: customer category structure
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/19/2019 8:14 AM
 */
@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.ENTITY_NAME)
public class BCcEffectiveCustomerCategoryStructureEO extends BCcCommonEO implements BCiEffectiveCustomerCategoryStructureInfo {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CC_STRUCTURE_ITEM_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureItemId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureId;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.IS_CCS_ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCustomerCategoryStructureActive;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CREATE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date createDate;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId parentCustomerCategoryId;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.PARENT_CUSTOMER_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String parentCustomerCategoryName;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.PARENT_CUSTOMER_CATEGORY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String parentCustomerCategoryCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryName;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.IS_CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isChannel;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.IS_INTERNAL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isInternal;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.IS_ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CUSTOMER_CLUSTER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerClusterId;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CUSTOMER_CLUSTER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerClusterCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CUSTOMER_CLUSTER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerClusterName;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CUSTOMER_CLUSTER_SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer customerClusterSortOrder;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.PROCESSING_TYPE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String processingTypeCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.PROCESSING_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String processingTypeName;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String description;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.IS_DEMO_CAR_CUSTOMER_CATEGORY_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDemoCarCustomerCategory;

	@Type(type = BCcCustomerCategoryIncentiveTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.INCENTIVE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerCategoryIncentiveType incentiveType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.CUSTOMER_CATEGORY_KPI_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryKpiId;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CUSTOMER_CATEGORY_KPI_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryKpiName;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer sortOrder;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_STRUCTURE_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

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
	 * @return customer category structure id
	 */
	public BCcDataId getCustomerCategoryStructureId() {
		return customerCategoryStructureId;
	}

	/**
	 * @return the customerCategoryStructureActive
	 */
	public boolean isCustomerCategoryStructureActive() {
		return isCustomerCategoryStructureActive;
	}

	/**
	 * @return create date
	 */
	public Date getCreateDate() {
		return createDate;
	}

	/**
	 * @return customer category id
	 */
	@Override
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	/**
	 * @return parent customer category id
	 */
	@Override
	public BCcDataId getParentCustomerCategoryId() {
		return parentCustomerCategoryId;
	}

	@Override
	public String getParentCustomerCategoryName() {
		return parentCustomerCategoryName;
	}

	@Override
	public String getParentCustomerCategoryCode() {
		return parentCustomerCategoryCode;
	}

	/**
	 * @return customer category name
	 */
	@Override
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @return customer category code
	 */
	@Override
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @return the demoCarCustomerCategory
	 */
	@Override
	public boolean isDemoCarCustomerCategory() {
		return isDemoCarCustomerCategory;
	}

	@Override
	public BCnCustomerCategoryIncentiveType getIncentiveType() {
		return incentiveType;
	}

	@Override
	public BCcDataId getCustomerCategoryKpiId() {
		return customerCategoryKpiId;
	}

	@Override
	public String getCustomerCategoryKpiName() {
		return customerCategoryKpiName;
	}

	@Override
	public boolean isChannel() {
		return isChannel;
	}

	/**
	 * @return the internal
	 */
	public boolean isInternal() {
		return isInternal;
	}

	/**
	 * @return active
	 */
	@Override
	public boolean isActive() {
		return active;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	@Override
	public BCcDataId getCustomerClusterId() {
		return customerClusterId;
	}

	/**
	 * @return the customerClusterCode
	 */
	public String getCustomerClusterCode() {
		return customerClusterCode;
	}

	@Override
	public String getCustomerClusterName() {
		return customerClusterName;
	}

	/**
	 * @return the customerClusterSortOrder
	 */
	public Integer getCustomerClusterSortOrder() {
		return customerClusterSortOrder;
	}

	/**
	 * @return the processingTypeCode
	 */
	public String getProcessingTypeCode() {
		return processingTypeCode;
	}

	/**
	 * @return the processingTypeName
	 */
	public String getProcessingTypeName() {
		return processingTypeName;
	}

	/**
	 * @return sort order
	 */
	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
