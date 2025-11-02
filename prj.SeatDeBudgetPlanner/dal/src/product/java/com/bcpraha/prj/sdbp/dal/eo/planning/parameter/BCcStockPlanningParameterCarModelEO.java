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
 * Title: {@link BCcStockPlanningParameterCarModelEO}
 * </p>
 * <p>
 * Description: Stock planning parameter car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 14/05/2021 18:26
 */
@Entity
@Table(name = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcStockPlanningParameterCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.STOCK_PP_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.STOCK_PP_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.STOCK_PP_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId stockPlanningParameterCarModelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.STOCK_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	private BCcStockPlanningParameterEO stockPlanningParameter;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_STOCK_PP_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	/**
	 * {@link BCcStockPlanningParameterCarModelEO}
	 */
	public BCcStockPlanningParameterCarModelEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getStockPlanningParameterCarModelId();
	}

	/**
	 * Gets stock planning parameter car model id.
	 *
	 * @return the stock planning parameter car model id
	 */
	public BCcDataId getStockPlanningParameterCarModelId() {
		return stockPlanningParameterCarModelId;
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
