package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCorrectionPlanningParameterDetailOTO}
 * </p>
 * <p>
 * Description: Correction planning parameter detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:46
 */
@PlTO
@BlTO
public interface BCiCorrectionPlanningParameterDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return standard planning parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_ID_NULLABLE)
	BCcDataId getCorrectionPlanningParameterId();

	/**
	 * @return code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_CODE_LENGTH)
	String getCorrectionPlanningParameterCode();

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
	 * @return PR code list
	 */
	@Valid
	List<String> getPrCodeList();

	/**
	 * @return customer category list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerCategoryList();

	/**
	 * @return the NADIN action list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getNadinActionList();

	/**
	 * @return the car model condition
	 */
	@Valid
	BCiCorrectionPlanningParameterCarModelConditionOTO getCarModelCondition();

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

	/**
	 * @return field descriptor list
	 */
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

	/* Action permissions */

	/**
	 * Indicates whether correction planning parameter can be created or not
	 *
	 * @return permission level for the correction planning parameter creation
	 */
	BCnPermissionLevel getCorrectionPlanningParameterCreationPermissionLevel();

	/**
	 * Indicates whether correction planning parameter can be modified or not
	 *
	 * @return permission level for the correction planning parameter modification
	 */
	BCnPermissionLevel getCorrectionPlanningParameterModificationPermissionLevel();

	/**
	 * Indicates whether correction planning parameter be deleted or not
	 *
	 * @return permission level for the correction planning parameter deletion
	 */
	BCnPermissionLevel getCorrectionPlanningParameterDeletionPermissionLevel();

}
