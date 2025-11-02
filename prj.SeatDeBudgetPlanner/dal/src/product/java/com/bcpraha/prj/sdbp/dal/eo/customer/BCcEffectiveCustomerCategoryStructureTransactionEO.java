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
 * Title: {@link BCcEffectiveCustomerCategoryStructureTransactionEO}
 * </p>
 * <p>
 * Description: Customer category structure transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 8/1/2023 4:48 PM
 */
@Entity
@Table(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.ENTITY_NAME)
public class BCcEffectiveCustomerCategoryStructureTransactionEO extends BCcCommonEO implements BCiEffectiveCustomerCategoryStructureInfo {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_TRN_ENTITY.CC_STRUCTURE_ITEM_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CC_STRUCTURE_ITEM_TRN_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureItemTransactionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CC_STRUCTURE_ITEM_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureItemId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_TRANSACTION_ENTITY.TRANSACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId transactionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureId;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.IS_CCS_ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCustomerCategoryStructureActive;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CREATE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date createDate;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.PARENT_CUSTOMER_CATEGORY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId parentCustomerCategoryId;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.PARENT_CUSTOMER_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String parentCustomerCategoryName;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.PARENT_CUSTOMER_CATEGORY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String parentCustomerCategoryCode;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryName;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCode;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String description;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.IS_CHANNEL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isChannel;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.IS_INTERNAL_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isInternal;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.IS_DEMO_CAR_CUSTOMER_CATEGORY_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDemoCarCustomerCategory;

	@Type(type = BCcCustomerCategoryIncentiveTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.INCENTIVE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerCategoryIncentiveType incentiveType;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.IS_ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isActive;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CUSTOMER_CLUSTER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerClusterId;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CUSTOMER_CLUSTER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerClusterCode;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CUSTOMER_CLUSTER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerClusterName;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CUSTOMER_CLUSTER_SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer customerClusterSortOrder;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.PROCESSING_TYPE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String processingTypeCode;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.PROCESSING_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String processingTypeName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.CUSTOMER_CATEGORY_KPI_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CUSTOMER_CATEGORY_KPI_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryKpiId;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CUSTOMER_CATEGORY_KPI_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryKpiName;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer sortOrder;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Column(name = BCcgMetadata.V_CC_STRUCTURE_TRN_ENTITY.IS_DELETED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDeleted;

	/**
	 * Constructs {@link BCcCustomerCategoryStructureItemTransactionEO}
	 */
	public BCcEffectiveCustomerCategoryStructureTransactionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryStructureItemTransactionId();
	}

	/**
	 * @return the customerCategoryStructureItemTransactionId
	 */
	public BCcDataId getCustomerCategoryStructureItemTransactionId() {
		return customerCategoryStructureItemTransactionId;
	}

	/**
	 * @return the customerCategoryStructureItemId
	 */
	public BCcDataId getCustomerCategoryStructureItemId() {
		return customerCategoryStructureItemId;
	}

	/**
	 * @return the transactionId
	 */
	public BCcDataId getTransactionId() {
		return transactionId;
	}

	/**
	 * @return the customerCategoryStructureId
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
	 * @return the createDate
	 */
	public Date getCreateDate() {
		return createDate;
	}

	/**
	 * @return the customerCategoryId
	 */
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	/**
	 * @return the parentCustomerCategoryId
	 */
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
	 * @return the customerCategoryName
	 */
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @return the customerCategoryCode
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	@Override
	public boolean isChannel() {
		return isChannel;
	}

	/**
	 * @return the internal
	 */
	public Boolean getInternal() {
		return isInternal;
	}

	/**
	 * @return the demoCarCustomerCategory
	 */
	@Override
	public boolean isDemoCarCustomerCategory() {
		return isDemoCarCustomerCategory;
	}

	/**
	 * @return the incentiveType
	 */
	@Override
	public BCnCustomerCategoryIncentiveType getIncentiveType() {
		return incentiveType;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return isActive;
	}

	/**
	 * @return the validSince
	 */
	@Override
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the customerClusterId
	 */
	@Override
	public BCcDataId getCustomerClusterId() {
		return customerClusterId;
	}

	/**
	 * @return the customerClusterCode
	 */
	@Override
	public String getCustomerClusterCode() {
		return customerClusterCode;
	}

	/**
	 * @return the customerClusterName
	 */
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
	 * @return the customerCategoryKpiId
	 */
	@Override
	public BCcDataId getCustomerCategoryKpiId() {
		return customerCategoryKpiId;
	}

	/**
	 * @return the customerCategoryKpiName
	 */
	@Override
	public String getCustomerCategoryKpiName() {
		return customerCategoryKpiName;
	}

	/**
	 * @return the sortOrder
	 */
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

	/**
	 * @return is deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}
}
