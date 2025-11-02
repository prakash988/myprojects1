package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiTransportPlanningParameterDetailOTO}
 * </p>
 * <p>
 * Description: Transport planning parameter detail OTO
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
public interface BCiTransportPlanningParameterDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return standard planning parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_ID_NULLABLE)
	BCcDataId getTransportPlanningParameterId();

	/**
	 * @return code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_CODE_LENGTH)
	String getTransportPlanningParameterCode();

	/**
	 * @return car model list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getCarModelList();

	/**
	 * @return transship point
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getTransshipPoint();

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

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

	/* Field permissions */

	/**
	 * @return car model list field permission
	 */
	BCnPermissionLevel getCarModelListFieldPermissionLevel();

	/**
	 * @return transship point field permission
	 */
	BCnPermissionLevel getTransshipPointFieldPermissionLevel();

	/**
	 * @return valid since field permission
	 */
	BCnPermissionLevel getValidSinceFieldPermissionLevel();

	/**
	 * @return valid until field permission
	 */
	BCnPermissionLevel getValidUntilFieldPermissionLevel();

	/**
	 * @return active field permission
	 */
	BCnPermissionLevel getActiveFieldPermissionLevel();


	/* Action permissions */

	/**
	 * Indicates whether transport planning parameter can be created or not
	 *
	 * @return permission level for the transport planning parameter creation
	 */
	BCnPermissionLevel getTransportPlanningParameterCreationPermissionLevel();

	/**
	 * Indicates whether transport planning parameter can be modified or not
	 *
	 * @return permission level for the transport planning parameter modification
	 */
	BCnPermissionLevel getTransportPlanningParameterModificationPermissionLevel();

	/**
	 * Indicates whether transport planning parameter be deleted or not
	 *
	 * @return permission level for the transport planning parameter deletion
	 */
	BCnPermissionLevel getTransportPlanningParameterDeletionPermissionLevel();

}
