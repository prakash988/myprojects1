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
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterCarModelHistoryEO}
 * </p>
 * <p>
 * Description: Stock Planning Parameter Car Model History EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 15/05/2021 11:12
 */
@Entity
@Table(name = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcStockPlanningParameterCarModelHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.STOCK_PP_CM_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.STOCK_PP_CM_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.STOCK_PP_CM_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId stockPlanningParameterCarModelHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.STOCK_PP_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.STOCK_PP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.STOCK_PP_HISTORY_ID_NULLABLE)
	private BCcStockPlanningParameterHistoryEO stockPlanningParameterHistory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CM_HISTORY_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	/**
	 * {@link BCcStockPlanningParameterCarModelHistoryEO}
	 */
	public BCcStockPlanningParameterCarModelHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getStockPlanningParameterCarModelHistoryId();
	}

	/**
	 * Gets stock planning parameter car model history id.
	 *
	 * @return the stock planning parameter car model history id
	 */
	public BCcDataId getStockPlanningParameterCarModelHistoryId() {
		return stockPlanningParameterCarModelHistoryId;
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
	 * Gets car model.
	 *
	 * @return the car model
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * Sets car model.
	 *
	 * @param aCarModel the car model
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}
}
