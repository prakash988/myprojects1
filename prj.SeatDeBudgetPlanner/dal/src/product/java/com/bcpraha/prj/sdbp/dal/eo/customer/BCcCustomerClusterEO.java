package com.bcpraha.prj.sdbp.dal.eo.customer;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerClusterEO}
 * </p>
 * <p>
 * Description: Customer cluster EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/26/2023 2:07 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerClusterEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_ID_NULLABLE, unique = true)
	private BCcDataId customerClusterId;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_CODE_LENGTH)
	private String customerClusterCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_NAME_LENGTH)
	private String customerClusterName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.PROCESSING_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.PROCESSING_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.PROCESSING_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.PROCESSING_TYPE_ID_NULLABLE)
	private BCcProcessingTypeEO processingType;

	/**
	 * {@link BCcCustomerClusterEO}
	 */
	public BCcCustomerClusterEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerClusterId();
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
	 * @param aCustomerClusterCode the customerClusterCode
	 */
	public void setCustomerClusterCode(String aCustomerClusterCode) {
		customerClusterCode = aCustomerClusterCode;
	}

	/**
	 * @return the customerClusterName
	 */
	public String getCustomerClusterName() {
		return customerClusterName;
	}

	/**
	 * @param aCustomerClusterName the customerClusterName
	 */
	public void setCustomerClusterName(String aCustomerClusterName) {
		customerClusterName = aCustomerClusterName;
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

	/**
	 * @return the processingType
	 */
	public BCcProcessingTypeEO getProcessingType() {
		return processingType;
	}

	/**
	 * @param aProcessingType the processingType
	 */
	public void setProcessingType(BCcProcessingTypeEO aProcessingType) {
		processingType = aProcessingType;
	}

}
