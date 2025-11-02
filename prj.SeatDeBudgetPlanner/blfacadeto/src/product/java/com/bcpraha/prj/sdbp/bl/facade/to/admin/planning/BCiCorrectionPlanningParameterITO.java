package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCorrectionPlanningParameterITO}
 * </p>
 * <p>
 * Description: Correction planning parameter ITO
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
public interface BCiCorrectionPlanningParameterITO extends BCiInputDataObject {

	/**
	 * @return parameter discriminator
	 */
	@Nullable(false)
	BCnPlanningParameterDiscriminator getParameterDiscriminator();

	/**
	 * @return parameter type
	 */
	@Nullable(false)
	BCnPlanningParameterType getParameterType();

	/**
	 * @return car model list
	 */
	@Valid
	List<String> getPrCodeList();

	/**
	 * @return car model list
	 */
	@Valid
	List<BCcDataId> getCustomerCategoryList();

	/**
	 * @return NADIN action list
	 */
	@Valid
	List<BCiCorrectionPlanningParameterNadinActionITO> getNadinActionList();

	/**
	 * @return car model condition
	 */
	@Valid
	BCiCorrectionPlanningParameterCarModelConditionITO getCarModelCondition();

	/**
	 * @return valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_CORRECTION_PP_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_CORRECTION_PP_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return correction in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_IN_DAYS_NULLABLE)
	Integer getCorrectionInDays();

	/**
	 * @return active
	 */
	boolean isActive();

	/**
	 * @return description
	 */
	String getDescription();

}
