package com.bcpraha.prj.sdbp.dal.eo.customer;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProcessingTypeEO}
 * </p>
 * <p>
 * Description: Processing type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/26/2023 3:36 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcProcessingTypeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_ID_NULLABLE)
	private BCcDataId processingTypeId;

	@Nullable(BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_CODE_NULLABLE, length = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_CODE_LENGTH)
	private String processingTypeCode;

	@Nullable(BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_NAME_NULLABLE, length = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.PROCESSING_TYPE_NAME_LENGTH)
	private String processingTypeName;

	@Nullable(BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCU_PROCESSING_TYPE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CLUSTER_EO.PROCESSING_TYPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.PROMOTE_ACTION_TYPE_EO.SORT_ORDER)
	private final Collection<BCcCustomerClusterEO> customerClusterCollection = new ArrayList<>();

	/**
	 * {@link BCcProcessingTypeEO}
	 */
	public BCcProcessingTypeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProcessingTypeId();
	}

	/**
	 * @return the processingTypeId
	 */
	public BCcDataId getProcessingTypeId() {
		return processingTypeId;
	}

	/**
	 * @return the processingTypeCode
	 */
	public String getProcessingTypeCode() {
		return processingTypeCode;
	}

	/**
	 * @param aProcessingTypeCode the processingTypeCode
	 */
	public void setProcessingTypeCode(String aProcessingTypeCode) {
		processingTypeCode = aProcessingTypeCode;
	}

	/**
	 * @return the processingTypeName
	 */
	public String getProcessingTypeName() {
		return processingTypeName;
	}

	/**
	 * @param aProcessingTypeName the processingTypeName
	 */
	public void setProcessingTypeName(String aProcessingTypeName) {
		processingTypeName = aProcessingTypeName;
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
	 * @return the customerClusterCollection
	 */
	public Collection<BCcCustomerClusterEO> getCustomerClusterCollection() {
		return customerClusterCollection;
	}

}
