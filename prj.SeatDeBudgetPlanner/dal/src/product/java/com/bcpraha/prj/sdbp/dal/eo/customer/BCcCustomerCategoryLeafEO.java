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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryLeafEO}
 * </p>
 * <p>
 * Description: Customer Category Leaf
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.08.2019 12:30
 */
@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.ENTITY_NAME)
public class BCcCustomerCategoryLeafEO extends BCcCommonEO {

	@Id
	private BCcCustomerCategoryLeafPrimaryKeyEO primaryKey;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CUSTOMER_CATEGORY_2_LEVEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategory2LevelId;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryName;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCode;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureId;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.IS_INTERNAL_FIELD_NAME, insertable = false, updatable = false)
	private boolean internal;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CUSTOMER_CLUSTER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerClusterId;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CUSTOMER_CLUSTER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerClusterCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CUSTOMER_CLUSTER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerClusterName;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CUSTOMER_CLUSTER_SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer customerClusterSortOrder;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.PROCESSING_TYPE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String processingTypeCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.PROCESSING_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String processingTypeName;

	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.SORT_ORDER_FIELD_NAME)
	private Integer sortOrder;

	@Override
	protected Object getBusinessKey() {
		return customerCategoryId;
	}

	/**
	 * @return the primaryKey
	 */
	public BCcCustomerCategoryLeafPrimaryKeyEO getPrimaryKey() {
		return primaryKey;
	}

	/**
	 * @return the carCategoryStructureId
	 */
	public BCcDataId getCustomerCategoryStructureId() {
		return customerCategoryStructureId;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the internal
	 */
	public boolean isInternal() {
		return internal;
	}

	/**
	 * @return the customerClusterId
	 */
	public BCcDataId getCustomerClusterId() {
		return customerClusterId;
	}

	/**
	 * @return the customerClusterCode
	 */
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
	 * @return the customerCategoryId
	 */
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	/**
	 * @return the customerCategory2LevelId
	 */
	public BCcDataId getCustomerCategory2LevelId() {
		return customerCategory2LevelId;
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
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
