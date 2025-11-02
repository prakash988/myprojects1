package com.bcpraha.prj.sdbp.bl.facade.planning.volume;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiNewVolumeForecastPlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiNewVolumeForecastPlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiVolumeForecastPlanDetailOTO;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanningFacade}
 * </p>
 * <p>
 * Description: Volume forecast planning facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2022 14:44
 */
@Validated
public interface BCiVolumeForecastPlanningFacade {

	/**
	 * @param aPlanningInstrumentInputId planning instrument input id
	 * @return data for new volume forecast plan OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiNewVolumeForecastPlanOTO getNewVolumeForecastPlan(@NotNull BCcDataId aPlanningInstrumentInputId);

	/**
	 * Creates volume forecast plan
	 *
	 * @param aNewVolumeForecastPlanITO new volume forecast plan data
	 * @return volume forecast plan id
	 */
	@NotNull
	BCcDataId createVolumeForecastPlan(@NotNull @Valid @ValidTO BCiNewVolumeForecastPlanITO aNewVolumeForecastPlanITO);

	/**
	 * Get identifier to the generated volume forecast plan template.
	 *
	 * @param aPlanningInstrumentInputId planning instrument input id
	 * @param aDataSourceType data source
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getVolumeForecastPlanTemplate(
			@NotNull BCcDataId aPlanningInstrumentInputId,
			BCnDataSourceType aDataSourceType);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aPlanningInstrumentInputId planning instrument input id
	 * @param aDataSourceType data source
	 * @return process ID
	 */
	@NotNull
	String getVolumeForecastPlanTemplateAsyncProcess(
			@NotNull BCcDataId aPlanningInstrumentInputId,
			BCnDataSourceType aDataSourceType);

	/**
	 * @param aVolumeForecastPlanId the identifier of the volume forecast plan
	 * @return volume forecast plan detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiVolumeForecastPlanDetailOTO getVolumeForecastPlanDetail(@NotNull BCcDataId aVolumeForecastPlanId);

	/**
	 * Get identifier to the generated volume forecast data.
	 *
	 * @param aVolumeForecastPlanId the identifier of the volume forecast plan
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getVolumeForecastPlanDataExport(@NotNull BCcDataId aVolumeForecastPlanId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aVolumeForecastPlanId the identifier of the volume forecast plan
	 * @return process ID
	 */
	@NotNull
	String getVolumeForecastPlanDataExportAsyncProcess(@NotNull BCcDataId aVolumeForecastPlanId);

	/**
	 * @param aVolumeForecastPlanId volume forecast plan id
	 * @param aChangeTimestamp change timestamp
	 */
	void publishVolumeForecastPlan(
			@NotNull BCcDataId aVolumeForecastPlanId,
			@NotNull Long aChangeTimestamp);

}
