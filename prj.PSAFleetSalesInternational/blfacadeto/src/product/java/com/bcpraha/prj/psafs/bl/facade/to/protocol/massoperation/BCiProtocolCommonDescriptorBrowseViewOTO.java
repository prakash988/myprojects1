package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.Valid;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolCommonDescriptorBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol common descriptor browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.09.2024 12:19
 */
@PlTO
public interface BCiProtocolCommonDescriptorBrowseViewOTO<T extends BCiOutputDataObject> extends BCiBaseDataListOTO<T> {

	/**
	 * @return process info
	 */
	@Valid
	BCiProtocolMassOperationProcessInfoOTO getProcessInfo();

	/* Permissions */

	/**
	 * @return action permissions data
	 */
	@Valid
	BCiProtocolMassOperationActionPermissionsOTO getActionPermissions();

	/**
	 * @return permission level for exporting protocol descriptor list
	 */
	BCnPermissionLevel getProtocolDescriptorListExportPermissionLevel();
}
