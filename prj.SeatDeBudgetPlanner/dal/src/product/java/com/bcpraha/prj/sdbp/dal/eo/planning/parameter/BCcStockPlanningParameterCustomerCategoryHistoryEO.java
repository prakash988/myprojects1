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
 * Title: {@link BCcStockPlanningParameterCustomerCategoryHistoryEO}
 * </p>
 * <p>
 * Description: Stock Planning Parameter Customer Category History EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 15/05/2021 11:33
 */
@Entity
@Table(name = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcStockPlanningParameterCustomerCategoryHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.STOCK_PP_CC_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.STOCK_PP_CC_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.STOCK_PP_CC_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId stockPlanningParameterCustomerCategoryHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.STOCK_PP_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.STOCK_PP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.STOCK_PP_HISTORY_ID_NULLABLE)
	private BCcStockPlanningParameterHistoryEO stockPlanningParameterHistory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CC_HISTORY_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	/**
	 * {@link BCcStockPlanningParameterCustomerCategoryHistoryEO}
	 */
	public BCcStockPlanningParameterCustomerCategoryHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getStockPlanningParameterCustomerCategoryHistoryId();
	}

	/**
	 * Gets stock planning parameter customer category history id.
	 *
	 * @return the stock planning parameter customer category history id
	 */
	public BCcDataId getStockPlanningParameterCustomerCategoryHistoryId() {
		return stockPlanningParameterCustomerCategoryHistoryId;
	}

	/**
	 * Gets stock planning parameter history.
	 *
	 * @return the stock planning parameter history
	 */
	public BCcStockPlanningParameterHistoryEO getStockPlanningParameterHistory() {
		return stockPlanningParameterHistory;
	}

	/**
	 * Sets stock planning parameter history.
	 *
	 * @param aStockPlanningParameterHistory the stock planning parameter history
	 */
	public void setStockPlanningParameterHistory(BCcStockPlanningParameterHistoryEO aStockPlanningParameterHistory) {
		stockPlanningParameterHistory = aStockPlanningParameterHistory;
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
