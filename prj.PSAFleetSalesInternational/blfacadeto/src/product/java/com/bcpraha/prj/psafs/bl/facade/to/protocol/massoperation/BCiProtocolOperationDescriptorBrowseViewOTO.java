package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolOperationDescriptorItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolOperationDescriptorBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol operation descriptor browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.06.2023 16:24
 */
@PlTO
public interface BCiProtocolOperationDescriptorBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolOperationDescriptorItemOTO> {

	/**
	 * Gets state changed by username
	 *
	 * @return state changed by username
	 */
	String getOperationStateChangedByUserName();

	/**
	 * Gets state changed at
	 *
	 * @return state changed at
	 */
	Date getOperationStateChangedAt();

	/**
	 * Gets created by username
	 *
	 * @return created by username
	 */
	String getCreatedByUserName();

	/**
	 * Gets created at
	 *
	 * @return created at
	 */
	Date getCreatedAt();


	/* Permissions */

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolOperationDescriptorListExportPermissionLevel();

}
