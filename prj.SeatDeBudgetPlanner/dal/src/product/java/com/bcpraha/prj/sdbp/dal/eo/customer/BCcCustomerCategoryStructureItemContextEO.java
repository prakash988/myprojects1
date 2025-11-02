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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureItemContextEO}
 * </p>
 * <p>
 * Description: Customer Category Structure Item Context EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 19.10.2023 12:35
 */
@Entity
@Table(name = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryStructureItemContextEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.CCS_ITEM_CONTEXT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.CCS_ITEM_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.CCS_ITEM_CONTEXT_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureItemContextId;

	@Nullable(BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.CC_STRUCTURE_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.CC_STRUCTURE_ITEM_ID_NULLABLE)
	private BCcCustomerCategoryStructureItemEO customerCategoryStructureItem;

	@Nullable(BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.DATA_SOURCE_TYPE_NULLABLE)
	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.DATA_SOURCE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.DATA_SOURCE_TYPE_NULLABLE)
	private BCnDataSourceType dataSourceType;

	@Nullable(BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.IS_DEFAULT_PLANNING_CC_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.IS_DEFAULT_PLANNING_CC_FIELD_NAME, nullable = BCcgMetadata.LCU_CCS_ITEM_CONTEXT_ENTITY.IS_DEFAULT_PLANNING_CC_NULLABLE)
	private boolean isDefaultPlanningCustomerCategory;

	/**
	 * {@link BCcCustomerCategoryStructureItemContextEO}
	 */
	public BCcCustomerCategoryStructureItemContextEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return customerCategoryStructureItemContextId;
	}

	/**
	 * @return the customerCategoryStructureItemContextId
	 */
	public BCcDataId getCustomerCategoryStructureItemContextId() {
		return customerCategoryStructureItemContextId;
	}

	/**
	 * @return the customerCategoryStructureItemEO
	 */
	public BCcCustomerCategoryStructureItemEO getCustomerCategoryStructureItem() {
		return customerCategoryStructureItem;
	}

	/**
	 * @param aCustomerCategoryStructureItemEO the customerCategoryStructureItemEO
	 */
	public void setCustomerCategoryStructureItem(BCcCustomerCategoryStructureItemEO aCustomerCategoryStructureItemEO) {
		customerCategoryStructureItem = aCustomerCategoryStructureItemEO;
	}

	/**
	 * @return the dataSourceType
	 */
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	/**
	 * @param aDataSourceType the dataSourceType
	 */
	public void setDataSourceType(BCnDataSourceType aDataSourceType) {
		dataSourceType = aDataSourceType;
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
}
