package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.Date;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoteActionVersionITO}
 * </p>
 * <p>
 * Description: Promote action version ITO
 *
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.02.2020 15:38
 */
@PlTO
public interface BCiPromoteActionVersionITO extends BCiInputDataObject {

	/**
	 * @return the start date of the promote action
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the end date of the promote action
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return volume basic version
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VOLUME_PLANNING_SHEET_ID_NULLABLE)
	BCcDataId getVolumeBasisVersionId();

	/**
	 * @return the car model condition for the promote action
	 */
	@Valid
	BCiPromoteActionConditionITO getCarModelCondition();

	/**
	 * @return the customer category condition for the promote action
	 */
	@Valid
	BCiPromoteActionConditionITO getCustomerCategoryCondition();

	/**
	 * @return the external action condition for the promote action
	 */
	@Valid
	BCiPromoteActionExternalActionConditionITO getExternalActionCondition();

}
