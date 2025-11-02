package com.bcpraha.prj.sdbp.dal.eo.planning;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcForecastPlanningInstrumentInputEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.0$
 */

@Entity
@Table(name = BCcgMetadata.DPL_FORECAST_PI_INPUT_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPL_FORECAST_PI_INPUT_ENTITY.PI_INPUT_ID_FIELD_NAME)
public class BCcForecastPlanningInstrumentInputEO extends BCcPlanningInstrumentInputEO {

	@Nullable(BCcgMetadata.DPL_FORECAST_PI_INPUT_ENTITY.FORECAST_PI_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_FORECAST_PI_INPUT_ENTITY.FORECAST_PI_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_FORECAST_PI_INPUT_ENTITY.FORECAST_PI_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_FORECAST_PI_INPUT_ENTITY.FORECAST_PI_ID_NULLABLE)
	private BCcForecastPlanningInstrumentEO forecastPlanningInstrument;

	/**
	 * Constructs {@link BCcForecastPlanningInstrumentInputEO}
	 */
	public BCcForecastPlanningInstrumentInputEO() {
	}

	/**
	 * Gets forecastPlanningInstrument
	 *
	 * @return forecastPlanningInstrument
	 */
	public BCcForecastPlanningInstrumentEO getForecastPlanningInstrument() {
		return forecastPlanningInstrument;
	}

	/**
	 * Sets forecastPlanningInstrument
	 *
	 * @param aForecastPlanningInstrument forecastPlanningInstrument
	 */
	public void setForecastPlanningInstrument(BCcForecastPlanningInstrumentEO aForecastPlanningInstrument) {
		forecastPlanningInstrument = aForecastPlanningInstrument;
	}
}
