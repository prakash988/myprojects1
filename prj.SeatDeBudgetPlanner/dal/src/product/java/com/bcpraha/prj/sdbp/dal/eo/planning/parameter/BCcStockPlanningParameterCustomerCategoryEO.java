package com.bcpraha.prj.sdbp.dal.eo.planning.parameter;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterCustomerCategoryEO}
 * </p>
 * <p>
 * Description: Stock planning parameter customer category EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 14/05/2021 18:30
 */
@Entity
@Table(name = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.SEQUENCE_NAME)
})
public class BCcStockPlanningParameterCustomerCategoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.STOCK_PP_CC_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.STOCK_PP_CC_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.STOCK_PP_CC_ID_NULLABLE, unique = true)
	private BCcDataId stockPlanningParameterCustomerCategoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.STOCK_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	private BCcStockPlanningParameterEO stockPlanningParameter;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CC_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	/**
	 * {@link BCcStockPlanningParameterCustomerCategoryEO}
	 */
	public BCcStockPlanningParameterCustomerCategoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getStockPlanningParameterCustomerCategoryId();
	}

	/**
	 * Gets stock planning parameter id.
	 *
	 * @return the stock planning parameter id
	 */
	public BCcDataId getStockPlanningParameterCustomerCategoryId() {
		return stockPlanningParameterCustomerCategoryId;
	}

	/**
	 * Gets stock planning parameter.
	 *
	 * @return the stock planning parameter
	 */
	public BCcStockPlanningParameterEO getStockPlanningParameter() {
		return stockPlanningParameter;
	}

	/**
	 * Sets stock planning parameter.
	 *
	 * @param aStockPlanningParameter the stock planning parameter
	 */
	public void setStockPlanningParameter(BCcStockPlanningParameterEO aStockPlanningParameter) {
		stockPlanningParameter = aStockPlanningParameter;
	}

	/**
	 * Gets customer category.
	 *
	 * @return the customer category
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * Sets customer category.
	 *
	 * @param aCustomerCategory the customer category
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}
}
