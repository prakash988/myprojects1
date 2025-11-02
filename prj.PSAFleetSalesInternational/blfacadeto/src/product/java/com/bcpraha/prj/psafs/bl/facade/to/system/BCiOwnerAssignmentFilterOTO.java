package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiOwnerAssignmentFilterOTO}
 * </p>
 * <p>
 * Description: Owner assignment filter OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.01.2022 11:41
 */
@PlTO
public interface BCiOwnerAssignmentFilterOTO extends BCiOutputDataObject {

	/**
	 * @return owner user field permission level
	 */
	BCnOwnerAssignmentFilterType getFilterType();

	/**
	 * @return owner user
	 */
	BCiKeyValueOTO<BCcDataId, String> getOwnerUser();

	/**
	 * @return owner area
	 */
	BCiKeyValueOTO<BCcDataId, String> getOwnerArea();

	/**
	 * @return owner user field permission level
	 */
	BCnPermissionLevel getOwnerUserFiledPermissionLevel();

	/**
	 * @return owner area field permission level
	 */
	BCnPermissionLevel getOwnerAreaFieldPermissionLevel();

}
