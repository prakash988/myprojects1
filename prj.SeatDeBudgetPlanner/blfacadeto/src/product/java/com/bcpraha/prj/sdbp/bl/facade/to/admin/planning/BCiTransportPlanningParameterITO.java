package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiTransportPlanningParameterITO}
 * </p>
 * <p>
 * Description: Transport planning parameter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:48
 */
@PlTO
@BlTO
public interface BCiTransportPlanningParameterITO extends BCiInputDataObject {

	/**
	 * @return car model list
	 */
	@Valid
	List<BCcDataId> getCarModelList();

	/**
	 * @return transship point
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	BCcDataId getTransshipPointId();

	/**
	 * @return valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return transit in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSIT_IN_DAYS_NULLABLE)
	@Min(0)
	Integer getTransitInDays();

	/**
	 * @return transship in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_IN_DAYS_NULLABLE)
	@Min(0)
	Integer getTransshipInDays();

	/**
	 * @return transport in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSIT_TO_DEALER_IN_DAYS_NULLABLE)
	@Min(0)
	Integer getTransitToDealerInDays();

	/**
	 * @return active
	 */
	boolean isActive();

}
