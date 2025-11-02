package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareUserRole;

/**
 * <p>
 * Title: {@link BCiProtocolOverviewOTO}
 * </p>
 * <p>
 * Description: Protocol overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.02.2021 15:05
 */
@PlTO
public interface BCiProtocolOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return customer care user role
	 */
	BCnCustomerCareUserRole getCustomerCareUserRole();

	/**
	 * @return owner user
	 */
	BCiKeyValueOTO<BCcDataId, String> getOwnerUser();

	/**
	 * @return responsible user group list
	 */
	@Valid
	List<BCiProtocolOverviewItemOTO> getResponsibleUserGroupList();

	/**
	 * @return state list
	 */
	@Valid
	List<BCiProtocolOverviewItemOTO> getStateList();

	/**
	 * @return permission for care type modification change
	 */
	BCnPermissionLevel getCustomerCareUserRoleFilterModificationPermissionLevel();

	/**
	 * @return permission level for accessing protocol list
	 */
	BCnPermissionLevel getViewProtocolListPermissionLevel();

}
