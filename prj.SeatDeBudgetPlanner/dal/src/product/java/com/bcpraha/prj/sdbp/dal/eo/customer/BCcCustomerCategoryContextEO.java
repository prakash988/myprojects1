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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningInstrumentTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryContextEO}
 * </p>
 * <p>
 * Description: customer category context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/31/2019 4:40 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryContextEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.CC_CONTEXT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.CC_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.CC_CONTEXT_ID_NULLABLE, unique = true)
	private BCcDataId customerCategoryContextId;

	@Nullable(BCcgMetadata.LCU_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	@Nullable(BCcgMetadata.LCU_CC_CONTEXT_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.LCU_CC_CONTEXT_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE)
	@Type(type = BCcPlanningInstrumentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.PLANNING_INSTRUMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE, length = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.PLANNING_INSTRUMENT_TYPE_LENGTH)
	private BCnPlanningInstrumentType planningInstrumentType;

	@Nullable(BCcgMetadata.LCU_CC_CONTEXT_ENTITY.DATA_SOURCE_TYPE_NULLABLE)
	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.DATA_SOURCE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.DATA_SOURCE_TYPE_NULLABLE, length = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.DATA_SOURCE_TYPE_LENGTH)
	private BCnDataSourceType dataSourceType;

	@Nullable(BCcgMetadata.LCU_CC_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	private Boolean active;

	@Nullable(BCcgMetadata.LCU_CC_CONTEXT_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_CONTEXT_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcCustomerCategoryContextEO}
	 */
	public BCcCustomerCategoryContextEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryContextId();
	}

	/**
	 * @return the customerCategoryContextId
	 */
	public BCcDataId getCustomerCategoryContextId() {
		return customerCategoryContextId;
	}

	/**
	 * @return the customer category
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @return year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return the planningInstrumentType
	 */
	public BCnPlanningInstrumentType getPlanningInstrumentType() {
		return planningInstrumentType;
	}

	/**
	 * @return the dataSourceType
	 */
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	/**
	 * @return active
	 */
	public Boolean getActive() {
		return active;
	}

	/**
	 * @return sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}
}
