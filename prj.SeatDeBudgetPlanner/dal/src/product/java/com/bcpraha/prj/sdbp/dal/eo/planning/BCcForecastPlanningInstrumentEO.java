package com.bcpraha.prj.sdbp.dal.eo.planning;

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
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcForecastPeriodTypeTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcForecastPlanningInstrumentEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.2$
 */
@Entity
@Table(name = BCcgMetadata.DPL_FORECAST_PI_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_FORECAST_PI_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_FORECAST_PI_ENTITY.SEQUENCE_NAME)
})
public class BCcForecastPlanningInstrumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_FORECAST_PI_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_FORECAST_PI_ENTITY.FORECAST_PI_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_FORECAST_PI_ENTITY.FORECAST_PI_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_FORECAST_PI_ENTITY.FORECAST_PI_ID_NULLABLE, unique = true)
	private BCcDataId forecastPlanningInstrumentId;

	@Nullable(BCcgMetadata.DPL_FORECAST_PI_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_FORECAST_PI_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_FORECAST_PI_ENTITY.PLANNING_INSTRUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_FORECAST_PI_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	private BCcPlanningInstrumentEO planningInstrument;

	@Nullable(BCcgMetadata.DPL_FORECAST_PI_ENTITY.FORECAST_PERIOD_TYPE_NULLABLE)
	@Type(type = BCcForecastPeriodTypeTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_FORECAST_PI_ENTITY.FORECAST_PERIOD_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_FORECAST_PI_ENTITY.FORECAST_PERIOD_TYPE_NULLABLE, length = BCcgMetadata.DPL_FORECAST_PI_ENTITY.FORECAST_PERIOD_TYPE_LENGTH)
	private BCnForecastPeriodType forecastPeriodType;

	/**
	 * Constructs {@link BCcForecastPlanningInstrumentEO}
	 */
	public BCcForecastPlanningInstrumentEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getForecastPlanningInstrumentId();
	}

	/**
	 * @return the forecastPlanningInstrumentId
	 */
	public BCcDataId getForecastPlanningInstrumentId() {
		return forecastPlanningInstrumentId;
	}

	/**
	 * @return the planningInstrument
	 */
	public BCcPlanningInstrumentEO getPlanningInstrument() {
		return planningInstrument;
	}

	/**
	 * @param aPlanningInstrument the planningInstrument to set
	 */
	public void setPlanningInstrument(BCcPlanningInstrumentEO aPlanningInstrument) {
		planningInstrument = aPlanningInstrument;
	}

	/**
	 * Gets forecastPeriodType
	 *
	 * @return forecastPeriodType
	 */
	public BCnForecastPeriodType getForecastPeriodType() {
		return forecastPeriodType;
	}

	/**
	 * Sets forecastPeriodType
	 *
	 * @param aForecastPeriodType forecastPeriodType
	 */
	public void setForecastPeriodType(BCnForecastPeriodType aForecastPeriodType) {
		forecastPeriodType = aForecastPeriodType;
	}
}
