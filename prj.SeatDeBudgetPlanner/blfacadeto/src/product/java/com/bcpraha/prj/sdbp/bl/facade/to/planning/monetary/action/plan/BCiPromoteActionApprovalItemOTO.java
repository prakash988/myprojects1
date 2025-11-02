package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoteActionApprovalItemOTO}
 * </p>
 * <p>
 * Description: Promote action approval item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.02.2020 8:52
 */
@PlTO(idProperty = "promoteActionSectionApprovalId")
public interface BCiPromoteActionApprovalItemOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return promote section
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.PA_SECTION_APPROVAL_ID_NULLABLE)
	BCcDataId getPromoteActionSectionApprovalId();

	/**
	 * @return approval type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.APPROVAL_STATE_NULLABLE)
	BCnPromoteActionApprovalState getPromoteActionApprovalState();

	/**
	 * @return user role
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	BCnUserRole getUserRole();

	/**
	 * @return change by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.CHANGED_BY_NULLABLE)
	String getChangeByUserName();

	/**
	 * @return change at
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangeAt();

	/**
	 * @return version number
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.APPROVED_IN_VERSION_ID_NULLABLE)
	Integer getApprovedInVersionNumber();

	/**
	 * @return permission level for modification of the promote action version approval
	 */
	BCnPermissionLevel getPromoteActionApprovalStateModificationPermissionLevel();

}
