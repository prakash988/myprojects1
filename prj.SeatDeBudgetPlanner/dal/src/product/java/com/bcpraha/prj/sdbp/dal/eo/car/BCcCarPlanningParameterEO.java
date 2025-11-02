package com.bcpraha.prj.sdbp.dal.eo.car;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarPlanningParameterEO}
 * </p>
 * <p>
 * Description: The car planning parameter entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 1. 11. 2021 10:34:57
 */
@Entity
@Table(name = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.SEQUENCE_NAME)
})
public class BCcCarPlanningParameterEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CAR_PLANNING_PARAMETER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CAR_PLANNING_PARAMETER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CAR_PLANNING_PARAMETER_ID_NULLABLE, unique = true)
	private BCcDataId carPlanningParameterId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CAR_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CAR_ID_NULLABLE)
	private BCcCarEO car;

	@Nullable(BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.TRANSPORT_PLANNING_PARAM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.TRANSPORT_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.TRANSPORT_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.TRANSPORT_PLANNING_PARAM_ID_NULLABLE)
	private BCcTransportPlanningParameterEO transportPlanningParameter;

	@Nullable(BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.STOCK_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	private BCcStockPlanningParameterEO stockPlanningParameter;

	@Nullable(BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CORRECTION_PLANNING_PARAM_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_PLANNING_PARAMETER_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	private BCcCorrectionPlanningParameterEO correctionPlanningParameter;

	/**
	 * Constructs {@link BCcCarPlanningParameterEO}
	 */
	public BCcCarPlanningParameterEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return geCarPlanningParameterId();
	}

	/**
	 * @return the carPlanningParameterId
	 */
	public BCcDataId geCarPlanningParameterId() {
		return carPlanningParameterId;
	}

	/**
	 * @return the car
	 */
	public BCcCarEO getCar() {
		return car;
	}

	/**
	 * @param aCar the car to set
	 */
	public void setCar(BCcCarEO aCar) {
		car = aCar;
	}

	/**
	 * @return the transportPlanningParameter
	 */
	public BCcTransportPlanningParameterEO getTransportPlanningParameter() {
		return transportPlanningParameter;
	}

	/**
	 * @param aTransportPlanningParameter the transportPlanningParameter
	 */
	public void setTransportPlanningParameter(BCcTransportPlanningParameterEO aTransportPlanningParameter) {
		transportPlanningParameter = aTransportPlanningParameter;
	}

	/**
	 * @return the stockPlanningParameter
	 */
	public BCcStockPlanningParameterEO getStockPlanningParameter() {
		return stockPlanningParameter;
	}

	/**
	 * @param aStockPlanningParameter the stockPlanningParameter
	 */
	public void setStockPlanningParameter(BCcStockPlanningParameterEO aStockPlanningParameter) {
		stockPlanningParameter = aStockPlanningParameter;
	}

	/**
	 * @return the correctionPlanningParameter
	 */
	public BCcCorrectionPlanningParameterEO getCorrectionPlanningParameter() {
		return correctionPlanningParameter;
	}

	/**
	 * @param aCorrectionPlanningParameter the correctionPlanningParameter
	 */
	public void setCorrectionPlanningParameter(BCcCorrectionPlanningParameterEO aCorrectionPlanningParameter) {
		correctionPlanningParameter = aCorrectionPlanningParameter;
	}
}
